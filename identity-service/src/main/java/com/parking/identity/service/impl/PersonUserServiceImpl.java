package com.parking.identity.service.impl;

import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.request.CreatePersonUserRequest;
import com.parking.identity.dto.request.UpdatePersonUserRequest;
import com.parking.identity.dto.response.PersonUserResponse;
import com.parking.identity.dto.response.RoleResponse;
import com.parking.identity.entity.Person;
import com.parking.identity.entity.User;
import com.parking.identity.exception.DuplicateResourceException;
import com.parking.identity.exception.ResourceNotFoundException;
import com.parking.identity.mapper.PersonMapper;
import com.parking.identity.mapper.RoleMapper;
import com.parking.identity.mapper.UserMapper;
import com.parking.identity.repository.PersonRepository;
import com.parking.identity.repository.UserRepository;
import com.parking.identity.service.PersonUserService;
import com.parking.identity.service.UserRoleService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class PersonUserServiceImpl implements PersonUserService {

    private final PersonRepository personRepository;
    private final UserRepository userRepository;
    private final PersonMapper personMapper;
    private final UserMapper userMapper;
    private final RoleMapper roleMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;

    @Override
    @Transactional
    public PersonUserResponse create(CreatePersonUserRequest request) {
        validateCreateDuplicates(request);

        Person person = personMapper.toEntity(request.person());
        User user = new User();
        user.setPerson(person);
        user.setUsername(request.user().username());
        user.setPasswordHash(passwordEncoder.encode(request.user().password()));
        person.setUser(user);

        return toResponse(personRepository.save(person));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonUserResponse> findAll() {
        return personRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonUserResponse findById(UUID id) {
        return toResponse(findPerson(id));
    }

    @Override
    @Transactional
    public PersonUserResponse update(UUID id, UpdatePersonUserRequest request) {
        Person person = findPerson(id);
        validateUpdateDuplicates(id, request);

        personMapper.updateEntity(person, request.person());
        User user = person.getUser();
        user.setUsername(request.username());
        if (StringUtils.hasText(request.password())) {
            user.setPasswordHash(passwordEncoder.encode(request.password()));
        }

        return toResponse(personRepository.save(person));
    }

    @Override
    @Transactional
    public PersonUserResponse changeStatus(UUID id, ChangeStatusRequest request) {
        Person person = findPerson(id);
        User user = getAssociatedUser(person);

        person.setActive(request.active());
        user.setActive(request.active());

        if (Boolean.FALSE.equals(request.active())) {
            userRoleService.deactivateActiveAssignments(user.getIdPerson());
        }

        return toResponse(personRepository.save(person));
    }

    private void validateCreateDuplicates(CreatePersonUserRequest request) {
        if (personRepository.existsByDni(request.person().dni())) {
            throw new DuplicateResourceException("DNI already exists");
        }
        if (personRepository.existsByEmail(request.person().email())) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (userRepository.existsByUsername(request.user().username())) {
            throw new DuplicateResourceException("Username already exists");
        }
    }

    private void validateUpdateDuplicates(UUID id, UpdatePersonUserRequest request) {
        if (personRepository.existsByDniAndIdNot(request.person().dni(), id)) {
            throw new DuplicateResourceException("DNI already exists");
        }
        if (personRepository.existsByEmailAndIdNot(request.person().email(), id)) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (userRepository.existsByUsernameAndIdPersonNot(request.username(), id)) {
            throw new DuplicateResourceException("Username already exists");
        }
    }

    private Person findPerson(UUID id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with id " + id));
    }

    private User getAssociatedUser(Person person) {
        if (person.getUser() == null) {
            throw new ResourceNotFoundException("User not found for person id " + person.getId());
        }
        return person.getUser();
    }

    private PersonUserResponse toResponse(Person person) {
        List<RoleResponse> roles = person.getUser().getUserRoles().stream()
                .filter(userRole -> Boolean.TRUE.equals(userRole.getActive()))
                .filter(userRole -> Boolean.TRUE.equals(userRole.getRole().getActive()))
                .map(userRole -> roleMapper.toResponse(userRole.getRole()))
                .toList();
        return new PersonUserResponse(
                personMapper.toResponse(person),
                userMapper.toResponse(person.getUser(), roles)
        );
    }
}

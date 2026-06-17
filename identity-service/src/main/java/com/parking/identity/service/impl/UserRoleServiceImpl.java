package com.parking.identity.service.impl;

import com.parking.identity.dto.request.AssignRolesRequest;
import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.response.UserRoleResponse;
import com.parking.identity.entity.Role;
import com.parking.identity.entity.User;
import com.parking.identity.entity.UserRole;
import com.parking.identity.entity.UserRoleId;
import com.parking.identity.exception.BadRequestException;
import com.parking.identity.exception.ResourceNotFoundException;
import com.parking.identity.repository.RoleRepository;
import com.parking.identity.repository.UserRepository;
import com.parking.identity.repository.UserRoleRepository;
import com.parking.identity.service.UserRoleService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    @Transactional
    public List<UserRoleResponse> assignRoles(UUID userId, AssignRolesRequest request) {
        User user = findUser(userId);
        validateActiveUser(user);
        List<UserRole> assignments = request.roleIds().stream()
                .map(roleId -> assignRole(user, roleId))
                .toList();
        return userRoleRepository.saveAll(assignments).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRoleResponse> findRolesByUser(UUID userId) {
        findUser(userId);
        return userRoleRepository.findByUser_IdPersonAndActiveTrue(userId).stream()
                .filter(userRole -> Boolean.TRUE.equals(userRole.getRole().getActive()))
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserRoleResponse changeStatus(UUID userId, UUID roleId, ChangeStatusRequest request) {
        User user = findUser(userId);
        UserRole assignment = userRoleRepository.findById(new UserRoleId(userId, roleId))
                .orElseThrow(() -> new ResourceNotFoundException("Role assignment not found"));
        if (Boolean.TRUE.equals(request.active())) {
            validateActiveUser(user);
            validateActiveRole(assignment.getRole(), roleId);
        }
        assignment.setActive(request.active());
        return toResponse(userRoleRepository.save(assignment));
    }

    @Override
    @Transactional
    public void deactivateActiveAssignments(UUID userId) {
        findUser(userId);
        List<UserRole> activeAssignments = userRoleRepository.findByUser_IdPersonAndActiveTrue(userId);
        activeAssignments.forEach(assignment -> assignment.setActive(false));
        userRoleRepository.saveAll(activeAssignments);
    }

    private UserRole assignRole(User user, UUID roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id " + roleId));
        validateActiveRole(role, roleId);

        UserRoleId assignmentId = new UserRoleId(user.getIdPerson(), role.getId());
        return userRoleRepository.findById(assignmentId)
                .map(existing -> {
                    existing.setActive(true);
                    return existing;
                })
                .orElseGet(() -> new UserRole(user, role));
    }

    private User findUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + userId));
    }

    private void validateActiveUser(User user) {
        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new BadRequestException("Inactive user cannot receive roles: " + user.getIdPerson());
        }
    }

    private void validateActiveRole(Role role, UUID roleId) {
        if (!Boolean.TRUE.equals(role.getActive())) {
            throw new BadRequestException("Inactive role cannot be assigned: " + roleId);
        }
    }

    private UserRoleResponse toResponse(UserRole userRole) {
        return new UserRoleResponse(
                userRole.getUser().getIdPerson(),
                userRole.getRole().getId(),
                userRole.getRole().getName(),
                userRole.getActive(),
                userRole.getAssignedAt(),
                userRole.getUpdatedAt()
        );
    }
}

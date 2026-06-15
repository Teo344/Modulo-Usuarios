package com.parking.identity.service.impl;

import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.request.CreateRoleRequest;
import com.parking.identity.dto.response.RoleResponse;
import com.parking.identity.entity.Role;
import com.parking.identity.exception.DuplicateResourceException;
import com.parking.identity.exception.ResourceNotFoundException;
import com.parking.identity.mapper.RoleMapper;
import com.parking.identity.repository.RoleRepository;
import com.parking.identity.service.RoleService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    @Transactional
    public RoleResponse create(CreateRoleRequest request) {
        if (roleRepository.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateResourceException("Role name already exists");
        }
        return roleMapper.toResponse(roleRepository.save(roleMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> findAll() {
        return roleRepository.findAll().stream()
                .map(roleMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse findById(UUID id) {
        return roleMapper.toResponse(findRole(id));
    }

    @Override
    @Transactional
    public RoleResponse update(UUID id, CreateRoleRequest request) {
        Role role = findRole(id);
        if (roleRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
            throw new DuplicateResourceException("Role name already exists");
        }
        roleMapper.updateEntity(role, request);
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    @Transactional
    public RoleResponse changeStatus(UUID id, ChangeStatusRequest request) {
        Role role = findRole(id);
        role.setActive(request.active());
        return roleMapper.toResponse(roleRepository.save(role));
    }

    private Role findRole(UUID id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id " + id));
    }
}

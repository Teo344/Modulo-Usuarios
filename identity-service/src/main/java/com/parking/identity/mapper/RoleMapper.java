package com.parking.identity.mapper;

import com.parking.identity.dto.request.CreateRoleRequest;
import com.parking.identity.dto.response.RoleResponse;
import com.parking.identity.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public Role toEntity(CreateRoleRequest request) {
        Role role = new Role();
        updateEntity(role, request);
        return role;
    }

    public void updateEntity(Role role, CreateRoleRequest request) {
        role.setName(request.name());
        role.setDescription(request.description());
    }

    public RoleResponse toResponse(Role role) {
        return new RoleResponse(
                role.getId(),
                role.getName(),
                role.getDescription(),
                role.getActive(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }
}

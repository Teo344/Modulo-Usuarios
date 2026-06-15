package com.parking.identity.service;

import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.request.CreateRoleRequest;
import com.parking.identity.dto.response.RoleResponse;
import java.util.List;
import java.util.UUID;

public interface RoleService {

    RoleResponse create(CreateRoleRequest request);

    List<RoleResponse> findAll();

    RoleResponse findById(UUID id);

    RoleResponse update(UUID id, CreateRoleRequest request);

    RoleResponse changeStatus(UUID id, ChangeStatusRequest request);
}

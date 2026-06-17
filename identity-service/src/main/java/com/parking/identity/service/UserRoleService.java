package com.parking.identity.service;

import com.parking.identity.dto.request.AssignRolesRequest;
import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.response.UserRoleResponse;
import java.util.List;
import java.util.UUID;

public interface UserRoleService {

    List<UserRoleResponse> assignRoles(UUID userId, AssignRolesRequest request);

    List<UserRoleResponse> findRolesByUser(UUID userId);

    UserRoleResponse changeStatus(UUID userId, UUID roleId, ChangeStatusRequest request);

    void deactivateActiveAssignments(UUID userId);
}

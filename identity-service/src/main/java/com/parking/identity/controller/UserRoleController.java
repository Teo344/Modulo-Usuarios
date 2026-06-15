package com.parking.identity.controller;

import com.parking.identity.dto.request.AssignRolesRequest;
import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.response.UserRoleResponse;
import com.parking.identity.service.UserRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/{userId}/roles")
@RequiredArgsConstructor
@Tag(name = "User roles", description = "User role assignment endpoints")
public class UserRoleController {

    private final UserRoleService userRoleService;

    @PostMapping
    @Operation(summary = "Assign one or more roles to a user")
    public ResponseEntity<List<UserRoleResponse>> assignRoles(
            @PathVariable UUID userId,
            @Valid @RequestBody AssignRolesRequest request
    ) {
        return ResponseEntity.ok(userRoleService.assignRoles(userId, request));
    }

    @GetMapping
    @Operation(summary = "List roles assigned to a user")
    public ResponseEntity<List<UserRoleResponse>> findRolesByUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(userRoleService.findRolesByUser(userId));
    }

    @PatchMapping("/{roleId}/status")
    @Operation(summary = "Activate or deactivate a user-role assignment")
    public ResponseEntity<UserRoleResponse> changeStatus(
            @PathVariable UUID userId,
            @PathVariable UUID roleId,
            @Valid @RequestBody ChangeStatusRequest request
    ) {
        return ResponseEntity.ok(userRoleService.changeStatus(userId, roleId, request));
    }
}

package com.parking.identity.controller;

import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.request.CreatePersonUserRequest;
import com.parking.identity.dto.request.UpdatePersonUserRequest;
import com.parking.identity.dto.response.PersonUserResponse;
import com.parking.identity.service.PersonUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/person-users")
@RequiredArgsConstructor
@Tag(name = "Persons and users", description = "Person and user lifecycle endpoints")
public class PersonUserController {

    private final PersonUserService personUserService;

    @PostMapping
    @Operation(summary = "Create a person and its associated user in one transaction")
    public ResponseEntity<PersonUserResponse> create(@Valid @RequestBody CreatePersonUserRequest request) {
        PersonUserResponse response = personUserService.create(request);
        return ResponseEntity.created(URI.create("/api/person-users/" + response.person().id())).body(response);
    }

    @GetMapping
    @Operation(summary = "List persons with their users")
    public ResponseEntity<List<PersonUserResponse>> findAll() {
        return ResponseEntity.ok(personUserService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find a person with its user by UUID")
    public ResponseEntity<PersonUserResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(personUserService.findById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update person and user data")
    public ResponseEntity<PersonUserResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePersonUserRequest request
    ) {
        return ResponseEntity.ok(personUserService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Activate or deactivate a person and its user")
    public ResponseEntity<PersonUserResponse> changeStatus(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeStatusRequest request
    ) {
        return ResponseEntity.ok(personUserService.changeStatus(id, request));
    }
}

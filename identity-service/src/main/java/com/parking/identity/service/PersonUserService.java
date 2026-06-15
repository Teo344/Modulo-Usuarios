package com.parking.identity.service;

import com.parking.identity.dto.request.ChangeStatusRequest;
import com.parking.identity.dto.request.CreatePersonUserRequest;
import com.parking.identity.dto.request.UpdatePersonUserRequest;
import com.parking.identity.dto.response.PersonUserResponse;
import java.util.List;
import java.util.UUID;

public interface PersonUserService {

    PersonUserResponse create(CreatePersonUserRequest request);

    List<PersonUserResponse> findAll();

    PersonUserResponse findById(UUID id);

    PersonUserResponse update(UUID id, UpdatePersonUserRequest request);

    PersonUserResponse changeStatus(UUID id, ChangeStatusRequest request);
}

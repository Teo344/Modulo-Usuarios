package com.parking.identity.mapper;

import com.parking.identity.dto.response.RoleResponse;
import com.parking.identity.dto.response.UserResponse;
import com.parking.identity.entity.User;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user, List<RoleResponse> roles) {
        return new UserResponse(
                user.getIdPerson(),
                user.getUsername(),
                user.getActive(),
                user.getLastLogin(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                roles
        );
    }
}

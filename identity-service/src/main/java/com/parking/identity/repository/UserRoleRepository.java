package com.parking.identity.repository;

import com.parking.identity.entity.UserRole;
import com.parking.identity.entity.UserRoleId;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {

    @EntityGraph(attributePaths = "role")
    List<UserRole> findByUser_IdPerson(UUID userId);

    @EntityGraph(attributePaths = "role")
    List<UserRole> findByUser_IdPersonAndActiveTrue(UUID userId);
}

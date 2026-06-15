package com.parking.identity.repository;

import com.parking.identity.entity.User;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdPersonNot(String username, UUID idPerson);

    @Override
    @EntityGraph(attributePaths = "userRoles.role")
    Optional<User> findById(UUID id);
}

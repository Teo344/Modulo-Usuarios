package com.parking.identity.repository;

import com.parking.identity.entity.Person;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, UUID> {

    boolean existsByDni(String dni);

    boolean existsByEmail(String email);

    boolean existsByDniAndIdNot(String dni, UUID id);

    boolean existsByEmailAndIdNot(String email, UUID id);

    @Override
    @EntityGraph(attributePaths = "user")
    List<Person> findAll();

    @Override
    @EntityGraph(attributePaths = "user")
    Optional<Person> findById(UUID id);
}

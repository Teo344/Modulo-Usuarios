package com.parking.identity.mapper;

import com.parking.identity.dto.request.PersonRequest;
import com.parking.identity.dto.response.PersonResponse;
import com.parking.identity.entity.Person;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public Person toEntity(PersonRequest request) {
        Person person = new Person();
        updateEntity(person, request);
        return person;
    }

    public void updateEntity(Person person, PersonRequest request) {
        person.setDni(request.dni());
        person.setFirstName(request.firstName());
        person.setMiddleName(request.middleName());
        person.setLastName(request.lastName());
        person.setEmail(request.email());
        person.setPhone(request.phone());
        person.setAddress(request.address());
        person.setNationality(request.nationality());
    }

    public PersonResponse toResponse(Person person) {
        return new PersonResponse(
                person.getId(),
                person.getDni(),
                person.getFirstName(),
                person.getMiddleName(),
                person.getLastName(),
                person.getEmail(),
                person.getPhone(),
                person.getAddress(),
                person.getNationality(),
                person.getActive(),
                person.getCreatedAt(),
                person.getUpdatedAt()
        );
    }
}

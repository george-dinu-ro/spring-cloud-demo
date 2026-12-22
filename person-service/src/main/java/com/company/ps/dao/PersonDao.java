package com.company.ps.dao;

import jakarta.annotation.PostConstruct;
import com.company.ps.dto.PersonDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PersonDao {

    private final List<PersonDto> people = new ArrayList<>();

    @PostConstruct
    void init() {
        this.people.addAll(List.of(
                PersonDto.builder()
                        .id(1)
                        .firstName("John")
                        .lastName("Doe")
                        .departmentId(2)
                        .build(),
                PersonDto.builder()
                        .id(2)
                        .firstName("Jane")
                        .lastName("Smith")
                        .departmentId(1)
                        .build(),
                PersonDto.builder()
                        .id(3)
                        .firstName("Dan")
                        .lastName("Jones")
                        .departmentId(2)
                        .build(),
                PersonDto.builder()
                        .id(4)
                        .firstName("Mark")
                        .lastName("Leno")
                        .departmentId(2)
                        .build()
        ));
    }

    public List<PersonDto> findAll() {
        return this.people;
    }

    public Optional<PersonDto> findById(int id) {
        return this.people.stream().filter(p -> p.id() == id).findFirst();
    }

    public Optional<PersonDto> findByLastName(String firstName) {
        return this.people.stream().filter(p -> p.lastName().equals(firstName)).findFirst();
    }

    public List<PersonDto> findByDepartmentId(int id) {
        return this.people.stream().filter(p -> p.departmentId() == id).toList();
    }

}

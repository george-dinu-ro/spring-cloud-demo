package com.company.ds.dao;

import com.company.ds.dto.DepartmentDto;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentDao {

    private final List<DepartmentDto> departments = new ArrayList<>();

    @PostConstruct
    void init() {
        this.departments.addAll(List.of(
                DepartmentDto.builder()
                        .id(1)
                        .name("HR")
                        .build(),
                DepartmentDto.builder()
                        .id(2)
                        .name("IT")
                        .build(),
                DepartmentDto.builder()
                        .id(2)
                        .name("MANAGEMENT")
                        .build()));
    }

    public List<DepartmentDto> findAll() {
        return this.departments;
    }

    public Optional<DepartmentDto> findById(int id) {
        return this.departments.stream().filter(c -> c.id() == id).findFirst();
    }

    public Optional<DepartmentDto> findByName(String name) {
        return this.departments.stream().filter(c -> c.name().equals(name)).findFirst();
    }

}

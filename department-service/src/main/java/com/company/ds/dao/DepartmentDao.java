package com.company.ds.dao;

import com.company.ds.dto.CompactDepartmentDto;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentDao {

    private final List<CompactDepartmentDto> departments = new ArrayList<>();

    @PostConstruct
    void init() {
        this.departments.addAll(List.of(
                CompactDepartmentDto.builder()
                        .id(1)
                        .name("HR")
                        .build(),
                CompactDepartmentDto.builder()
                        .id(2)
                        .name("IT")
                        .build(),
                CompactDepartmentDto.builder()
                        .id(3)
                        .name("MANAGEMENT")
                        .build()));
    }

    public List<CompactDepartmentDto> findAll() {
        return this.departments;
    }

    public Optional<CompactDepartmentDto> findById(int id) {
        return this.departments.stream().filter(c -> c.id() == id).findFirst();
    }

    public Optional<CompactDepartmentDto> findByName(String name) {
        return this.departments.stream().filter(c -> c.name().equals(name)).findFirst();
    }

}

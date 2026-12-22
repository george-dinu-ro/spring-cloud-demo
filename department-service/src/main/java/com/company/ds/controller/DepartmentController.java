package com.company.ds.controller;

import com.company.ds.dto.DepartmentDto;
import com.company.ds.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/departments")
@RestController
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<DepartmentDto> findAll() {
        return this.departmentService.findAll();
    }

    @GetMapping("/{id}")
    public DepartmentDto findById(@PathVariable int id) {
        return this.departmentService.findById(id);
    }

    @GetMapping(params = "name")
    public DepartmentDto findByName(@RequestParam String name) {
        return this.departmentService.findByName(name);
    }

}

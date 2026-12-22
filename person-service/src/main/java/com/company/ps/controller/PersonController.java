package com.company.ps.controller;

import lombok.RequiredArgsConstructor;
import com.company.ps.dto.PersonDto;
import com.company.ps.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/people")
@RestController
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping
    List<PersonDto> findAll() {
        return this.personService.findAll();
    }

    @GetMapping("/{id}")
    PersonDto findById(@PathVariable int id) {
        return this.personService.findById(id);
    }

    @GetMapping(params = "lastName")
    PersonDto findByLastName(@RequestParam String lastName) {
        return this.personService.findByLastName(lastName);
    }

    @GetMapping("/department/{id}")
    List<PersonDto> findByDepartmentId(@PathVariable int id) {
        return this.personService.findByDepartmentId(id);
    }

}

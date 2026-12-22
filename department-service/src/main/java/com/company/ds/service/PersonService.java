package com.company.ds.service;

import com.company.ds.dto.PersonDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "person-service")
public interface PersonService {

    @GetMapping("/people")
    List<PersonDto> findAll();

    @GetMapping("/people/department/{id}")
    List<PersonDto> findByDepartmentId(@PathVariable int id);

}

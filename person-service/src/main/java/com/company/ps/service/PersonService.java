package com.company.ps.service;

import lombok.RequiredArgsConstructor;
import com.company.ps.dao.PersonDao;
import com.company.ps.dto.PersonDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonDao personDao;

    public List<PersonDto> findAll() {
        return this.personDao.findAll();
    }

    public PersonDto findById(int id) {
        return this.personDao.findById(id).orElse(null);
    }

    public PersonDto findByLastName(String lastName) {
        return this.personDao.findByLastName(lastName).orElse(null);
    }

    public List<PersonDto> findByDepartmentId(int id) {
        return this.personDao.findByDepartmentId(id);
    }

}

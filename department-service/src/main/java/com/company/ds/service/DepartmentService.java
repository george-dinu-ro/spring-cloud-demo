package com.company.ds.service;

import com.company.ds.dao.DepartmentDao;
import com.company.ds.dto.DepartmentDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentDao departmentDao;

    public List<DepartmentDto> findAll() {
        return this.departmentDao.findAll();
    }

    public DepartmentDto findById(Integer id) {
        return this.departmentDao.findById(id).orElse(null);
    }

    public DepartmentDto findByName(String name) {
        return this.departmentDao.findByName(name).orElse(null);
    }

}

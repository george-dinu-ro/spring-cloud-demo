package com.company.ds.service;

import com.company.ds.dao.DepartmentDao;
import com.company.ds.dto.CompactDepartmentDto;
import com.company.ds.dto.DepartmentDto;
import com.company.ds.dto.PersonDto;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final PersonService personService;

    private final DepartmentDao departmentDao;

    public List<DepartmentDto> findAll() {
        var compactDepartments = this.departmentDao.findAll();
        var people = this.personService.findAll();
        var departments = new ArrayList<DepartmentDto>();

        addPeopleToDepartments(compactDepartments, people, departments);

        return departments;
    }

    public DepartmentDto findById(Integer id) {
        var compactDepartment = this.departmentDao.findById(id).orElse(null);
        return getDepartment(compactDepartment);
    }

    public DepartmentDto findByName(String name) {
        var compactDepartment = this.departmentDao.findByName(name).orElse(null);
        return getDepartment(compactDepartment);
    }

    private static DepartmentDto toDepartment(CompactDepartmentDto compactDepartment) {
        return DepartmentDto.builder()
                .id(compactDepartment.id())
                .name(compactDepartment.name())
                .build();
    }

    private @Nullable DepartmentDto getDepartment(CompactDepartmentDto compactDepartment) {
        if (Objects.isNull(compactDepartment)) {
            return null;
        }

        var people = this.personService.findByDepartmentId(compactDepartment.id());

        if (CollectionUtils.isEmpty(people)) {
            return toDepartment(compactDepartment);
        }

        var compactPeople = people.stream().map(PersonDto::toCompactPersonDto).toList();

        return DepartmentDto.builder()
                .id(compactDepartment.id())
                .name(compactDepartment.name())
                .compactPeople(compactPeople)
                .build();
    }

    private void addPeopleToDepartments(List<CompactDepartmentDto> compactDepartments, List<PersonDto> people, List<DepartmentDto> departments) {
        compactDepartments
                .stream()
                .filter(Objects::nonNull)
                .forEach(compactDepartment -> addPeopleToDepartment(compactDepartment, people, departments));
    }

    private void addPeopleToDepartment(CompactDepartmentDto compactDepartment, List<PersonDto> people, List<DepartmentDto> departments) {
        var department = toDepartment(compactDepartment);

        people
                .stream()
                .filter(Objects::nonNull)
                .forEach(person -> addPersonToDepartment(compactDepartment, person, department));

        departments.add(department);
    }

    private void addPersonToDepartment(CompactDepartmentDto compactDepartment, PersonDto person, DepartmentDto department) {
        if (compactDepartment.id() == person.departmentId()) {
            department.getCompactPeople().add(person.toCompactPersonDto());
        }
    }

}

package my.company.ps.service;

import lombok.RequiredArgsConstructor;
import my.company.ps.dao.PersonDao;
import my.company.ps.dto.PersonDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonDao personDao;

    public List<PersonDto> findAll() {
        return this.personDao.findAll();
    }

    public Optional<PersonDto> findById(int id) {
        return this.personDao.findById(id);
    }

    public Optional<PersonDto> findByLastName(String lastName) {
        return this.personDao.findByLastName(lastName);
    }

}

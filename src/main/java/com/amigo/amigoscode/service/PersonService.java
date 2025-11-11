package com.amigo.amigoscode.service;

import com.amigo.amigoscode.dao.PersonDAO;
import com.amigo.amigoscode.model.Person;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PersonService {

    private final PersonDAO personDAO;

    @Autowired
    public PersonService(PersonDAO personDAO) {
        this.personDAO = personDAO;
    }

    public int addPerson(Person person) {
        return personDAO.insertPerson(person);
    }

    public List<Person> getAllPersons() {
        return personDAO.selectAllPersons();
    }

    public Optional<Person> getPersonById(UUID id) {
        return personDAO.selectPersonById(id);
    }

    public int updatePerson(UUID id , Person person) {
        return personDAO.updatePerson(id, person);
    }

    public int deletePersonById(UUID id) {
        return personDAO.deletePersonbyId(id);
    }
}

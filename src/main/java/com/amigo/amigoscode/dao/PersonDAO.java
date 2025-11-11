package com.amigo.amigoscode.dao;

import com.amigo.amigoscode.model.Person;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface PersonDAO {

    int insertPerson(UUID id , Person person);

    default int insertPerson(Person person) {
        return insertPerson(UUID.randomUUID(), person);
    }

    List<Person> selectAllPersons();

    Optional<Person> selectPersonById(UUID id);

    int updatePerson(UUID id , Person person);

    int deletePersonbyId(UUID id);


}

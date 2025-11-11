package com.amigo.amigoscode.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import com.amigo.amigoscode.model.Person;
import org.springframework.stereotype.Repository;

@Repository
public class PersonDataAccess implements PersonDAO{

    public static List<Person> DB = new ArrayList<>();

    @Override
    public int insertPerson(UUID id, Person person) {
        DB.add(new Person(id , person.getName()));
        return 1;
    }

    @Override
    public List<Person> selectAllPersons() {
        return DB;
    }

    @Override
    public Optional<Person> selectPersonById(UUID id) {
        return DB.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    @Override
    public int updatePerson(UUID id, Person person) {
        return selectPersonById(id)
                .map(p -> {
                    int index = DB.indexOf(p);
                    if (index >= 0) {
                        DB.set(index, new Person(id, person.getName()));
                        return 1;
                    }
                    return 0;
                }).orElse(0);
    }

    @Override
    public int deletePersonbyId(UUID id) {
        return selectPersonById(id).map(person -> {
            DB.remove(person);
            return 1;
        }).orElse(0);
    }
}

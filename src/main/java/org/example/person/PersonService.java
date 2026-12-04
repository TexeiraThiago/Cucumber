package org.example.person;

import org.example.person.model.Person;

import java.util.List;

public interface PersonService {

    List<Person> init();

    Person create(Person person);

    Person updatePerson(int id, String firstName, String lastName, int age);

    boolean deletePerson(int id);
}

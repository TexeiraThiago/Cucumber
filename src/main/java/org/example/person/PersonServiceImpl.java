package org.example.person;

import org.example.person.model.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonServiceImpl implements PersonService {

    private final List<Person> personList = new ArrayList<>();

    private int nextId = 1;

    @Override
    public List<Person> init() {
        personList.clear();
        nextId = 1;
        create(new Person("Thiago", "Teixeira", 39));
        create(new Person("Amanda", "Araujo", 36));
        create(new Person("Regina", "Teixeira", 74));
        return personList;
    }

    @Override
    public Person create(Person person) {
        if (person == null) {
            return null;
        }
        person.setId(nextId++);
        personList.add(person);
        return person;
    }

    @Override
    public Person updatePerson(int id, String firstName, String lastName, int age) {
        for (Person p : personList) {
            if (p.getId() == id) {
                p.setFirstName(firstName);
                p.setLastName(lastName);
                p.setAge(age);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean deletePerson(int id) {
        return personList.removeIf(p -> p.getId() == id);
    }
}

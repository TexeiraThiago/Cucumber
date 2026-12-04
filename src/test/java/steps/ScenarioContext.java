package steps;

import java.util.List;

import org.example.person.PersonService;
import org.example.person.PersonServiceImpl;
import org.example.person.model.Person;

/** State shared between steps and hooks; PicoContainer creates one instance per scenario. */
public class ScenarioContext {

    PersonService personService = new PersonServiceImpl();
    List<Person> personList;
    Person person;
    int actualSize;
    boolean deleted;

    void reset() {
        personService = new PersonServiceImpl();
        personList = null;
        person = null;
        actualSize = 0;
        deleted = false;
    }
}

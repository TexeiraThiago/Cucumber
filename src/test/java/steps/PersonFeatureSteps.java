package steps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;

import org.example.person.model.Person;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PersonFeatureSteps {

    private final ScenarioContext context;

    private String expectedName;
    private String expectedLastName;
    private int expectedAge;

    public PersonFeatureSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("a list of person with {int} person already stored")
    public void a_list_of_person_with_person_already_stored(int expectedSize) {
        context.personList = context.personService.init();
        assertThat(context.personList).hasSize(expectedSize);
    }

    @When("I check the size of the list of person")
    public void i_check_the_size_of_the_list() {
        context.actualSize = context.personList.size();
    }

    @Then("The list size is equal to {int}")
    public void the_list_size_is_equal_to(int expectedSize) {
        assertThat(context.actualSize).isEqualTo(expectedSize);
    }

    @Then("the list contains {int} persons")
    public void the_list_contains_persons(int expectedSize) {
        assertThat(context.personList).hasSize(expectedSize);
    }

    @When("I create a new person with random entries")
    public void i_create_a_new_person_with_random_entries() {
        context.person = context.personService.create(new Person("John", "Doe", 30));
    }

    @When("I create a new person with {string} and {string} and {int}")
    public void i_create_a_new_person_with_first_name_last_name_and_age(String name, String lastName, int age) {
        context.person = context.personService.create(new Person(name, lastName, age));
    }

    @When("I create the following persons:")
    public void i_create_the_following_persons(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            context.personService.create(new Person(
                    row.get("FirstName"), row.get("LastName"), Integer.parseInt(row.get("Age"))));
        }
    }

    @When("I try to create a null person")
    public void i_try_to_create_a_null_person() {
        context.person = context.personService.create(null);
    }

    @Then("I get the ID of the new person and the list contains more than {int} person")
    public void i_get_the_id_of_the_new_person_and_the_list_contains_more_than(int size) {
        assertThat(context.personList.size()).isGreaterThan(size);
        assertThat(context.person.getId()).as("Person should have an ID").isNotZero();
    }

    @Then("all the persons have a unique ID")
    public void all_the_persons_have_a_unique_id() {
        List<Integer> ids = context.personList.stream().map(Person::getId).toList();
        assertThat(ids).doesNotHaveDuplicates().doesNotContain(0);
    }

    @Then("no person is created")
    public void no_person_is_created() {
        assertThat(context.person).isNull();
    }

    @When("I update the person with ID {int} using {string} and {string} and {int}")
    public void i_update_the_person(int id, String name, String lastName, int age) {
        context.person = context.personService.updatePerson(id, name, lastName, age);
        expectedName = name;
        expectedLastName = lastName;
        expectedAge = age;
    }

    @Then("I get the person updated")
    public void i_get_the_person_updated() {
        assertThat(context.person).isNotNull();
        assertThat(context.person.getFirstName()).isEqualTo(expectedName);
        assertThat(context.person.getLastName()).isEqualTo(expectedLastName);
        assertThat(context.person.getAge()).isEqualTo(expectedAge);
    }

    @Then("the person is not found")
    public void the_person_is_not_found() {
        assertThat(context.person).isNull();
    }

    @When("I delete a person with ID {int}")
    public void i_delete_a_person_with_id(int id) {
        context.deleted = context.personService.deletePerson(id);
    }

    @Then("the person is deleted")
    public void the_person_is_deleted() {
        assertThat(context.deleted).isTrue();
    }

    @Then("nothing is deleted")
    public void nothing_is_deleted() {
        assertThat(context.deleted).isFalse();
    }
}

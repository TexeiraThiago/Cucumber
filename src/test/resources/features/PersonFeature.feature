#language: en
Feature: Person testing feature
# Scenarios to test our person service.
# No database is needed: persons are stored in a list in memory.

    Background:
        Given a list of person with 3 person already stored

    Scenario: Initializing a given list of person
        When I check the size of the list of person
        Then The list size is equal to 3

    Scenario: Creating a new person
        When I create a new person with random entries
        Then I get the ID of the new person and the list contains more than 3 person

    Scenario Outline: Bulk creation
        When I create a new person with "<FirstName>" and "<LastName>" and <Age>
        Then I get the ID of the new person and the list contains more than 3 person

        Examples:
            | FirstName | LastName | Age |
            | Thiago    | Teixeira | 39  |
            | Amanda    | Araujo   | 36  |
            | Regina    | Teixeira | 74  |

    Scenario: Creating several persons at once
        When I create the following persons:
            | FirstName | LastName | Age |
            | Ana       | Silva    | 20  |
            | Bruno     | Souza    | 41  |
        Then the list contains 5 persons
        And all the persons have a unique ID

    Scenario: Creating a null person
        When I try to create a null person
        Then no person is created
        And the list contains 3 persons

    Scenario Outline: Update a person by ID
        When I update the person with ID <ID> using "<FirstName>" and "<LastName>" and <Age>
        Then I get the person updated

        Examples:
            | ID | FirstName | LastName  | Age |
            | 1  | Thiago1   | Teixeira1 | 39  |
            | 2  | Amanda2   | Araujo2   | 36  |
            | 3  | Regina3   | Teixeira3 | 74  |

    Scenario: Updating a person that does not exist
        When I update the person with ID 99 using "Ghost" and "Person" and 1
        Then the person is not found

    Scenario: Delete a given person
        When I delete a person with ID 1
        Then the person is deleted
        And the list contains 2 persons

    Scenario: Deleting a person that does not exist
        When I delete a person with ID 99
        Then nothing is deleted
        And the list contains 3 persons

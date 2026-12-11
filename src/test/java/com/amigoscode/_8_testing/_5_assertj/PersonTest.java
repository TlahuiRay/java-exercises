package com.amigoscode._8_testing._5_assertj;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

/**
 * Exercise: AssertJ Fluent Assertions
 *
 * Practice using AssertJ's fluent assertion API for more readable tests.
 * AssertJ provides richer assertions than JUnit 5's built-in assertions.
 */
@DisplayName("AssertJ Person Tests")
class PersonTest {

    private Person alice;
    private Person bob;
    private Person charlie;
    private List<Person> people;

    @BeforeEach
    void setUp() {
        alice = new Person("Alice", 30, "alice@example.com");
        bob = new Person("Bob", 25, "bob@example.com");
        charlie = new Person("Charlie", 35, "charlie@work.com");
        people = List.of(alice, bob, charlie);
    }

    // TODO: 1 - Use assertThat(name).isEqualTo() to test a Person's name.
    //  Use assertThat(alice.getName()).isEqualTo("Alice").
    //  Also assert bob's name is "Bob".

    @Test
    @DisplayName("Verify Person's name")
    void testPersonName() {
        assertThat(alice.getName()).isEqualTo("Alice");
    }


    // TODO: 2 - Use assertThat(age).isGreaterThan() to test age comparisons.
    //  Assert that charlie's age is greater than bob's age.
    //  Assert that bob's age is between 20 and 30 (use isBetween).
    //  Assert that alice's age is greaterThanOrEqualTo(30).

    @Test
    @DisplayName("charlie's age is greater than bob's age")
    void testCharlieAge() {
        assertThat(alice.getAge()).isGreaterThan(bob.getAge());
    }

    @Test
    @DisplayName("bob's age is between 20 and 30")
    void testBobAge() {
        assertThat(bob.getAge()).isBetween(20,30);
    }

    @Test
    @DisplayName("alice's age is greater than 30")
    void testAliceAge() {
        assertThat(alice.getAge()).isGreaterThanOrEqualTo(30);
    }

    // TODO: 3 - Use assertThat(email).contains("@") to test email format.
    //  Assert that alice's email contains "@".
    //  Assert that alice's email endsWith("example.com").
    //  Assert that alice's email startsWith("alice").

    @Test
    @DisplayName("alice's email contains \"@\"")
    void testAliceEmailContainsAt() {
        assertThat(alice.getEmail()).contains("@");
    }

    @Test
    @DisplayName("alice's email endsWith \"example.com\"")
    void testAliceEmailEndsWith() {
        assertThat(alice.getEmail()).endsWith("example.com");
    }

    @Test
    @DisplayName("alice's email startsWith \"alice\"")
    void testAliceEmailStartsWith() {
        assertThat(alice.getEmail()).startsWith("alice");
    }

    // TODO: 4 - Use assertThat(list).hasSize().contains() to test the people list.
    //  Assert that the people list hasSize(3).
    //  Assert that the people list contains(alice, bob).
    //  Assert that the people list doesNotContain(new Person("Dave", 40, "dave@example.com")).

    @Test
    @DisplayName("People List has size 3")
    void testPeopleListHasSize() {
        assertThat(people.size()).isEqualTo(3);
    }

    @Test
    @DisplayName("People list contains alice and bob")
    void testPeopleListContainsAliceAndBob() {
        assertThat(people.contains(alice) && people.contains(bob)).isTrue();
    }

    @Test
    @DisplayName("People list doesnt cotain a new person")
    void testPeopleListDoesNotContainNewPerson() {
        assertThat(people.contains(new Person("Dave", 40, "dave@example.com"))).isFalse();
    }
    // TODO: 5 - Use assertThat(list).filteredOn().hasSize() to filter and test.
    //  Filter the people list where age > 28 and assert the filtered list has size 2.
    //  Hint: assertThat(people).filteredOn(p -> p.getAge() > 28).hasSize(2);
    //  Also filter where email contains "example.com" and assert size is 2.

    @Test
    @DisplayName("Verify People List filtered by Age has a size of 2")
    void testPeopleListFilteredByAge28() {
        assertThat(people)
                .filteredOn(p -> p.getAge() > 28).hasSize(2);
    }

    @Test
    @DisplayName("Verify that People list filtered by Email has a size of 2")
    void testPeopleListFilteredByEmail() {
        assertThat(people)
                .filteredOn(p -> p.getEmail().contains("example.com")).hasSize(2);
    }

    // TODO: 6 - Use assertThat(list).extracting("name").contains() to extract fields.
    //  Extract names from the people list and assert it contains "Alice", "Bob", "Charlie".
    //  Hint: assertThat(people).extracting(Person::getName).contains("Alice", "Bob", "Charlie");
    //  Also extract ages and verify they contain 30, 25, 35.

    @Test
    @DisplayName("Verify that list contains names \"Alice\", \"Bob\", \"Charlie\"")
    void testListExtractContainsNames() {
        assertThat(people)
                .extracting(Person::getName).contains("Alice", "Bob", "Charlie");
    }

    @Test
    @DisplayName("Verify that list contains ages 30, 25, 35")
    void testListExtractContainsAges() {
        assertThat(people)
                .extracting(Person::getAge).contains(30, 25, 35);
    }

    // TODO: 7 - Use assertThat(string).startsWith().endsWith() for string assertions.
    //  Assert that "Hello World" starts with "Hello" and ends with "World".
    //  Assert that "Hello World" containsIgnoringCase("hello").
    //  Assert that "Hello World" hasSize(11).
    //  Hint: Chain assertions like assertThat("Hello World").startsWith("Hello").endsWith("World");
    @Test
    @DisplayName("Test that \"Hello World\" starts with \"Hello\" and ends with \"World\"")
    void testStringStarsWithEndsWith() {
        assertThat("Hello World").startsWith("Hello").endsWith("World");
    }

    @Test
    @DisplayName("Test that \"Hello World\" contains ignoring case(\"hello\")")
    void testStringContainsIgnoringCase() {
        assertThat("Hello World").containsIgnoringCase("hello");
    }

    @Test
    @DisplayName("Test that \"Hello World\" has size of 11")
    void testStringSize() {
        assertThat("Hello World").hasSize(11);
    }


    // TODO: 8 - Test exception with assertThatThrownBy.
    //  Use assertThatThrownBy(() -> new Person(null, 25, "test@test.com"))
    //      .isInstanceOf(IllegalArgumentException.class)
    //      .hasMessageContaining("null");
    //  Also test that negative age throws IllegalArgumentException.
    //  Also test that invalid email throws IllegalArgumentException.


    @Test
    @DisplayName("Test that invalid name throws IllegalArgumentException")
    void testNullNameThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> new Person(null, 25, "test@test.com"))
              .isInstanceOf(IllegalArgumentException.class)
              .hasMessageContaining("null");
    }

    @Test
    @DisplayName("Test that negative age throws IllegalArgumentException")
    void testNegativeAgeThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> new Person("John Doe", -1, "test@test.com"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Test that invalid email throws IllegalArgumentException")
    void testInvalidEmailThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> new Person("John Doe", 25, "test+test.com"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}



package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of Person instances.
 *
 * Task 1 (Issue #1): Complete addPerson, removePerson,
 * countPeople, countMales, countFemales.
 *
 * Task 2 (Issue #2): Complete sortOnAge, sortOnHeight,
 * sortOnGender using Comparators.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    public void addPerson(Person person) {
        // Add person only if it is not null
        if (person != null) {
            people.add(person);
        }
    }

    public boolean removePerson(Person person) {
        // Remove person and return true if successful
        return people.remove(person);
    }

    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    public int countPeople() {
        // Return total number of people
        return people.size();
    }

    public int countMales() {
        // Count people where isMale() is true
        int count = 0;

        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }

        return count;
    }

    public int countFemales() {
        // Total people minus males
        return countPeople() - countMales();
    }

    public void sortOnAge() {
        // Sort people by age in ascending order
        people.sort(Comparator.comparingInt(Person::getAge));
    }

    public void sortOnHeight() {
        // Sort people by height in ascending order
        people.sort((p1, p2) ->
                Integer.compare(p1.getHeight(), p2.getHeight()));
    }

    public void sortOnGender() {
        // Sort people by gender using Boolean.compare
        people.sort((p1, p2) ->
                Boolean.compare(p1.isMale(), p2.isMale()));
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        buffer.append("People in census\n----------------\n");

        for (Person person : people) {
            buffer.append(person).append("\n");
        }

        buffer.append("----------------\n");
        return buffer.toString();
    }
}

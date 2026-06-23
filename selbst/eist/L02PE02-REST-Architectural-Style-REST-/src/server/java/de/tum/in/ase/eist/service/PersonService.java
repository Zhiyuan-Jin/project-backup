package de.tum.in.ase.eist.service;

import de.tum.in.ase.eist.model.Person;
import de.tum.in.ase.eist.util.PersonSortingOptions;
import org.apache.logging.log4j.util.PropertySource;
import org.apache.tomcat.jni.ProcErrorCallback;
import org.springframework.stereotype.Service;

import java.util.*;

import static de.tum.in.ase.eist.util.PersonSortingOptions.SortingOrder.ASCENDING;

@Service
public class PersonService {
    // do not change this
    private final List<Person> persons;

    public PersonService() {
        this.persons = new ArrayList<>();
    }

    public Person savePerson(Person person) {
        var optionalPerson = persons.stream().filter(existingPerson -> existingPerson.getId().equals(person.getId())).findFirst();
        if (optionalPerson.isEmpty()) {
            person.setId(UUID.randomUUID());
            persons.add(person);
            return person;
        } else {
            var existingPerson = optionalPerson.get();
            existingPerson.setFirstName(person.getFirstName());
            existingPerson.setLastName(person.getLastName());
            existingPerson.setBirthday(person.getBirthday());
            return existingPerson;
        }
    }

    public void deletePerson(UUID personId) {
        this.persons.removeIf(person -> person.getId().equals(personId));
    }

    public List<Person> getAllPersons(PersonSortingOptions sortingOptions) {
        // TODO Part 3: Add sorting here
        //  which sorts the list of Person according to the PersonSortingOptions parameter.
        //  Then update the getAllPersons methods in PersonResource
        //  and PersonController to pass the PersonSortingOptions in the HTTP request.

        List<Person> copied = new ArrayList<>(this.persons);
       Comparator<Person> comparator ;
       switch (sortingOptions.getSortField()){
           case BIRTHDAY :
               comparator = Comparator.comparing(Person::getBirthday);
               break;
           case LAST_NAME:
               comparator = Comparator.comparing(Person::getLastName);
               break;
           case FIRST_NAME:
               comparator = Comparator.comparing(Person::getFirstName);
               break;
           case ID:
               comparator = Comparator.comparing(Person::getId);
               break;
           default:
               comparator = Comparator.comparing(Person::getId);
               break;
       }
       if (sortingOptions.getSortingOrder() == PersonSortingOptions.SortingOrder.DESCENDING){
           comparator = comparator.reversed();
       }
       copied.sort(comparator);
        return copied;
    }
}

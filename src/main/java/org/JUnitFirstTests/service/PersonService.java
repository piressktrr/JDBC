package org.JUnitFirstTests.service;

import org.JUnitFirstTests.dominio.Person;

public class PersonService {
    public boolean isAdult(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person is null");
        }
        return person.getAge() >= 18;
    }
}

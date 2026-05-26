/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package example.domain;

import java.time.LocalDate;

public final class Person {

    public enum Gender {

        F, M
    }

    private String firstName;

    private String lastName;

    private Gender gender;

    private LocalDate dateOfBirth;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Person(String firstName, String lastName, Gender gender, LocalDate dateOfBirth) {
        this(firstName, lastName);
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLastName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gender getGender() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDate getDateOfBirth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

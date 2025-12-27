package com.airtribe.learntrack.entity;

public class Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;

    public Person() {
    }

    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }


    public String getDisplayName() {
        return firstName + " " + lastName;
    }


    public int getId() {
        return id;
    }
}

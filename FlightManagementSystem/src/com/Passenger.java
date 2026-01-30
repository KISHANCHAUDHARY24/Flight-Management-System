package com;

public class Passenger extends Person {  // Inheritance from Person
    private String passengerId;

    public Passenger(String name, String passengerId) {
        super(name);
        this.passengerId = passengerId;
    }

    public String getPassengerId() { return passengerId; }

    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + getName() + '\'' +
                ", passengerId='" + passengerId + '\'' +
                '}';
    }
}

class Person {  // Base class
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}
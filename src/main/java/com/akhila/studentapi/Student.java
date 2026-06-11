package com.akhila.studentapi;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
        @Id
    private long id; // Changed data type to long
    private String name;
    private int age;

    // No-argument constructor
    public Student() {
    }

    // Parameterized constructor updating ID to long
    public Student(long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getter for ID returning long
    public long getId() {
        return id;
    }

    // Setter for ID accepting long
    public void setId(long id) {
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for Age
    public int getAge() {
        return age;
    }

    // Setter for Age
    public void setAge(int age) {
        this.age = age;
    }
}



package com.bean;

import java.util.List;

public class Student {
    private String name;
    private int age;
    private List<String> subjects;
    private Address address;

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setSubjects(List<String> subjects) { this.subjects = subjects; }
    public void setAddress(Address address) { this.address = address; }

    public void display() {
        System.out.println(name + " - " + age + " - " + subjects + " - " + address);
        //satish - 25 - 123 Main St New York New York state 10001
    }
}

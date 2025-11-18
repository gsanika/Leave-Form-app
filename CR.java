package com.example.pproject;

public class CR
{

    private String name;
    private String contact;

    // Default constructor
    public CR() {
    }

    // Parameterized constructor
    public CR(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for contact
    public String getContact() {
        return contact;
    }

    // Setter for contact
    public void setContact(String contact) {
        this.contact = contact;
    }
}

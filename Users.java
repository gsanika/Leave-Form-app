package com.example.pproject;

public class Users {

    private String contact;
    private String password;

    public Users() {
        // Default constructor required for calls to DataSnapshot.getValue(Users.class)
    }

    public Users(String email, String password) {
        this.contact = email;
        this.password = password;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String email) {
        this.contact = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

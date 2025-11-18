package com.example.pproject;

public class Rector {

    public String name;
    public String hostelNo;
    public String contact;
    public String hostelType;

    // Default constructor required for calls to DataSnapshot.getValue(Rector.class)
    public Rector() {
    }

    public Rector(String name, String hostelNo, String contact, String hostelType) {
        this.name = name;
        this.hostelNo = hostelNo;
        this.contact = contact;
        this.hostelType = hostelType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHostelNo() {
        return hostelNo;
    }

    public void setHostelNo(String hostelNo) {
        this.hostelNo = hostelNo;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getHostelType() {
        return hostelType;
    }

    public void setHostelType(String hostelType) {
        this.hostelType = hostelType;
    }
}

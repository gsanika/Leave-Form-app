package com.example.pproject;

public class Student {
    private String name;
    private String dept;
    private String rollno;
    private String hostelno;
    private String roomno;
    private String village;
    private String email;
    private String contact1;
    private String contact2;

    // Default constructor required for calls to DataSnapshot.getValue(Student.class)
    public Student() {
    }

    public Student(String name, String dept, String rollno, String hostelno, String roomno,
                   String village, String email, String contact1, String contact2) {
        this.name = name;
        this.dept = dept;
        this.rollno = rollno;
        this.hostelno = hostelno;
        this.roomno = roomno;
        this.village = village;
        this.email = email;
        this.contact1 = contact1;
        this.contact2 = contact2;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public String getRollno() {
        return rollno;
    }

    public String getHostelno() {
        return hostelno;
    }

    public String getRoomno() {
        return roomno;
    }

    public String getVillage() {
        return village;
    }

    public String getEmail() {
        return email;
    }

    public String getContact1() {
        return contact1;
    }

    public String getContact2() {
        return contact2;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setRollno(String rollno) {
        this.rollno = rollno;
    }

    public void setHostelno(String hostelno) {
        this.hostelno = hostelno;
    }

    public void setRoomno(String roomno) {
        this.roomno = roomno;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContact1(String contact1) {
        this.contact1 = contact1;
    }

    public void setContact2(String contact2) {
        this.contact2 = contact2;
    }
}

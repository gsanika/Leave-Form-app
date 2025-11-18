package com.example.pproject;

public class Leaves {

    private String name; // Student name
    private String contact;
    private String hostelNo;
    private String leaveDate;
    private String returnDate;
    private String subject;
    private String village;
    private String status;
    private String firebaseKey; // Firebase key

    // Default constructor required for Firebase
    public Leaves() {}

    // Constructor with all fields
    public Leaves(String name, String contact, String hostelNo, String leaveDate, String returnDate,
                  String subject, String village, String status) {
        this.name = name;
        this.contact = contact;
        this.hostelNo = hostelNo;
        this.leaveDate = leaveDate;
        this.returnDate = returnDate;
        this.subject = subject;
        this.village = village;
        this.status = status;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getHostelNo() {
        return hostelNo;
    }

    public void setHostelNo(String hostelNo) {
        this.hostelNo = hostelNo;
    }

    public String getLeaveDate() {
        return leaveDate;
    }

    public void setLeaveDate(String leaveDate) {
        this.leaveDate = leaveDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFirebaseKey() {
        return firebaseKey;
    }

    public void setFirebaseKey(String firebaseKey) {
        this.firebaseKey = firebaseKey;
    }

    @Override
    public String toString() {
        return "Leaves{" +
                "name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", hostelNo='" + hostelNo + '\'' +
                ", leaveDate='" + leaveDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", subject='" + subject + '\'' +
                ", village='" + village + '\'' +
                ", status='" + status + '\'' +
                ", firebaseKey='" + firebaseKey + '\'' +
                '}';
    }
}

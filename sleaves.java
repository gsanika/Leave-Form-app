package com.example.pproject;

public class sleaves {
    private String name;
    private String contact;
    private String hostelNo;
    private String leaveDate;
    private String status; // Track leave status (e.g., "Approved by Rector")

    // Constructor
    public sleaves(String name, String contact, String hostelNo, String leaveDate, String status) {
        this.name = name;
        this.contact = contact;
        this.hostelNo = hostelNo;
        this.leaveDate = leaveDate;
        this.status = status;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getHostelNo() {
        return hostelNo;
    }

    public String getLeaveDate() {
        return leaveDate;
    }

    public String getStatus() {
        return status;
    }
}

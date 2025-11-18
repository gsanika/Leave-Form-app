package com.example.pproject;

public class LeaveRequest {

    private String name;
    private String subject;
    private String contact;    private String village;
    private String hostelNo;
    private String leaveDate;
    private String returnDate;
    private String status; // Status for general approval
    // Status for Chief Rector approval

    public LeaveRequest() {
        // Default constructor required for calls to DataSnapshot.getValue(LeaveRequest.class)
    }

    public LeaveRequest(String name, String subject, String hostelNo, String contact,
                        String village, String leaveDate, String returnDate, String status) {
        this.name = name;
        this.subject = subject;
        this.hostelNo = hostelNo;
        this.contact = contact;
        this.village = village;
        this.leaveDate = leaveDate;
        this.returnDate = returnDate;
        this.status = status;

    }

    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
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
}

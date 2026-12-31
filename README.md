# Hostel Leave Form App

Android app (Java, XML, Firebase) for applying for and approving hostel leave.

## Roles
- **Student:** registers, applies for leave and tracks its status
- **CR:** reviews and approves leave requests
- **Rector:** reviews leave requests and sees the student list

A request moves from *Pending* to *Approved by CR*, *Approved by Rector* or *Rejected*. Data is stored in Firebase Realtime Database.

## About this repository
It holds the Java sources, layouts and images only. It is not a complete Android Studio project (there is no `AndroidManifest.xml` or `app/` folder), so it does not build as it is.

To use the code, create a project with the package `com.example.pproject`, copy the files into the matching source and resource folders, and connect your own Firebase project.

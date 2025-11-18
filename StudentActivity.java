package com.example.pproject;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class StudentActivity extends AppCompatActivity {
    String userContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.student);
        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");
    }

    public void profileOpen(View v) {
        Intent i = new Intent(StudentActivity.this, Profile.class);
        i.putExtra("contact", userContact);
        startActivity(i);
    }

    public void logOut(View v) {
        // Clear any saved user data (e.g., shared preferences)
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear(); // Clear all stored data
        editor.apply(); // Apply changes

        // Display a logout message
        Toast.makeText(StudentActivity.this, "Logout successfully", Toast.LENGTH_LONG).show();

        // Redirect to the register screen and clear the activity stack
        Intent intent = new Intent(StudentActivity.this, register.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);

        // Finish the current activity
        finish();
    }

    public void leaveOpen(View v) {
        Intent i = new Intent(StudentActivity.this, leave.class);
        i.putExtra("contact", userContact);
        startActivity(i);
    }

    public void settingOpen(View v) {
        // Fetch the leave status for the student
        fetchLeaveStatus(userContact);
    }

    private void fetchLeaveStatus(String contact) {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("StudentLeaves");

        // Query the database to get the student's leave status based on their contact
        reference.orderByChild("contact").equalTo(contact).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // Assuming each student's leave data is stored under their contact number
                    for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                        String status = snapshot.child("status").getValue(String.class);
                        String approvalDate = snapshot.child("approvalDate").getValue(String.class);

                        // Display a dialog with the student's leave status
                        showLeaveStatusDialog(status, approvalDate);
                    }
                } else {
                    Toast.makeText(StudentActivity.this, "No leave request found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(StudentActivity.this, "Failed to fetch leave status", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showLeaveStatusDialog(String status, String approvalDate) {
        AlertDialog.Builder builder = new AlertDialog.Builder(StudentActivity.this);
        builder.setTitle("Leave Status");
        builder.setMessage("Your leave status: " + (status != null ? status : "No status yet") +
                "\nApproval Date: " + (approvalDate != null ? approvalDate : "Not approved yet"));
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}

package com.example.pproject;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class chiefRector extends AppCompatActivity {
    String userContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.chief_rectoe);
        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");
    }

    public void LeaveRequest(View v) {
        Intent i = new Intent(chiefRector.this, LeaveActivity.class);
        i.putExtra("contact", userContact);
        i.putExtra("userRole", "Chief Rector");
        startActivity(i);
    }

    public void profileOpen(View v) {
        Intent i = new Intent(chiefRector.this, CrProfile.class);
        i.putExtra("contact", userContact);
        startActivity(i);
    }

    public void logOut(View v) {
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Toast.makeText(chiefRector.this, "Logout successfully", Toast.LENGTH_LONG).show();

        Intent intent = new Intent(chiefRector.this, register.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);

        finish();
    }

    public void settingOpen(View v) {
        showDatePicker();
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(chiefRector.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        calendar.set(Calendar.YEAR, year);
                        calendar.set(Calendar.MONTH, month);
                        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                        String selectedDate = new SimpleDateFormat("dd-MM-yyyy", Locale.US).format(calendar.getTime());
                        fetchApprovedLeavesByDate(selectedDate);
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void fetchApprovedLeavesByDate(String selectedDate) {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("StudentLeaves");

        reference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                int count = 0;

                // Iterate through each student node (GH1, GH2, etc.)
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    String approvalDate = snapshot.child("approvalDate").getValue(String.class);

                    // Check if the approvalDate matches the selected date
                    if (selectedDate.equals(approvalDate)) {
                        count++;
                    }
                }

                // Show the count in an AlertDialog
                showApprovedCountDialog(selectedDate, count);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(chiefRector.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showApprovedCountDialog(String selectedDate, int count) {
        AlertDialog.Builder builder = new AlertDialog.Builder(chiefRector.this);
        builder.setTitle("Approved Leaves on " + selectedDate);
        builder.setMessage("On " + selectedDate + ", " + count + " student(s) were approved by Chief Rector.");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}

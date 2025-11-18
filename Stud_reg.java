package com.example.pproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pproject.Student;import com.example.pproject.StudentActivity;import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.regex.Pattern;

public class Stud_reg extends AppCompatActivity {
    EditText e1, e2, e3, e4, e5, e6, e7, e8, e9;
    Button b1;
    String userContact;

    // Firebase Database reference
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.stud_reg);

        // Initialize Firebase Database
        mDatabase = FirebaseDatabase.getInstance().getReference().child("Student");

        e1 = findViewById(R.id.sedt1);
        e2 = findViewById(R.id.sedt2);
        e3 = findViewById(R.id.sedt3);
        e4 = findViewById(R.id.sedt4);
        e5 = findViewById(R.id.sedt5);
        e6 = findViewById(R.id.sedt6);
        e7 = findViewById(R.id.sedt7);
        e8 = findViewById(R.id.sedt8);
        e9 = findViewById(R.id.sedt9);

        b1 = findViewById(R.id.sbtn);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = e1.getText().toString().trim();
                String s2 = e2.getText().toString().trim();
                String s3 = e3.getText().toString().trim();
                String s4 = e4.getText().toString().trim();
                String s5 = e5.getText().toString().trim();
                String s6 = e6.getText().toString().trim();
                String s7 = e7.getText().toString().trim();
                String s8 = e8.getText().toString().trim();
                String s9 = e9.getText().toString().trim();

                if (validateForm(s1, s2, s3, s4, s5, s6, s7, s8, s9)) {
                    // Create a new Student object
                    Student student = new Student(s1, s2, s3, s4, s5, s6, s7, s8, s9);

                    // Push the student object to Firebase Database
                    saveDataToFirebase(student, s8);
                } else {
                    Toast.makeText(Stud_reg.this, "Fill all Information Correctly", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private boolean validateForm(String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9) {
        boolean valid = true;

        if (TextUtils.isEmpty(s1)) {
            e1.setError("Name is required.");
            valid = false;
        } else if (s1.matches(".*\\d.*")) {
            e1.setError("Name cannot contain digits.");
            valid = false;
        } else {
            e1.setError(null);
        }

        if (TextUtils.isEmpty(s2)) {
            e2.setError("Class and Department are required.");
            valid = false;
        } else if (s2.matches(".*\\d.*")) {
            e2.setError("Invalid Class and Department.");
            valid = false;
        } else {
            e2.setError(null);
        }

        if (TextUtils.isEmpty(s3)) {
            e3.setError("Roll number is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(s3)) {
            e3.setError("Invalid Roll number.");
            valid = false;
        } else {
            e3.setError(null);
        }

        if (TextUtils.isEmpty(s4)) {
            e4.setError("Hostel number is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(s4) || s4.length() != 1) {
            e4.setError("Invalid Hostel number.");
            valid = false;
        } else {
            e4.setError(null);
        }

        if (TextUtils.isEmpty(s5)) {
            e5.setError("Room number is required.");
            valid = false;
        } else if (s5.length() >= 5) {
            e5.setError("Invalid Room number.");
            valid = false;
        } else {
            e5.setError(null);
        }

        if (TextUtils.isEmpty(s6)) {
            e6.setError("Village Name is required.");
            valid = false;
        } else if (s6.matches(".*\\d.*")) {
            e6.setError("Invalid Village Name.");
            valid = false;
        } else {
            e6.setError(null);
        }

        if (TextUtils.isEmpty(s7)) {
            e7.setError("Email is required.");
            valid = false;
        } else if (!isValidEmail(s7)) {
            e7.setError("Invalid email address.");
            valid = false;
        } else {
            e7.setError(null);
        }

        if (TextUtils.isEmpty(s8)) {
            e8.setError("Contact number is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(s8) || s8.length() != 10) {
            e8.setError("Invalid contact number. It should have 10 digits.");
            valid = false;
        } else {
            e8.setError(null);
        }

        if (TextUtils.isEmpty(s9)) {
            e9.setError("Alternate contact number is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(s9) || s9.length() != 10) {
            e9.setError("Invalid alternate contact number. It should have 10 digits.");
            valid = false;
        } else {
            e9.setError(null);
        }

        return valid;
    }

    public boolean isValidEmail(String email) {
        Pattern pattern = Patterns.EMAIL_ADDRESS;
        return pattern.matcher(email).matches();
    }

    private void saveDataToFirebase(Student student, String contact) {
        // Replace spaces and convert to lowercase for Firebase key
        userContact = contact.replaceAll("\\s+", "_").toLowerCase();

        mDatabase.child(userContact).setValue(student)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(Stud_reg.this, "Registration Successful", Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(Stud_reg.this, StudentActivity.class);
                            intent.putExtra("contact", contact); // Pass contact to next activity
                            startActivity(intent);
                        } else {
                            Toast.makeText(Stud_reg.this, "Registration Failed", Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}

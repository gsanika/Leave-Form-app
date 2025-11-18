package com.example.pproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pproject.CR;import com.example.pproject.chiefRector;import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Chief_reg extends AppCompatActivity {

    EditText e1, e3;
    Button b1;
    private DatabaseReference mDatabase;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cr_reg);

        // Initialize Firebase Database
        mDatabase = FirebaseDatabase.getInstance().getReference().child("CR");

        // Initialize Views
        e1 = findViewById(R.id.crrege1); // Name
        e3 = findViewById(R.id.crrege2); // Contact
        b1 = findViewById(R.id.crrege3); // Register Button

        // Button Click Listener
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    saveDataToFirebase();
                    // Open HODProfile Activity
                    Intent i = new Intent(Chief_reg.this, chiefRector.class);
                    startActivity(i);
                } else {
                    Toast.makeText(Chief_reg.this, "Fill all information correctly", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    // Validate Form Fields
    private boolean validateForm() {
        boolean valid = true;

        // Get input values
        String name = e1.getText().toString().trim();
        String contact = e3.getText().toString().trim();

        // Validate name
        if (TextUtils.isEmpty(name)) {
            e1.setError("Name is required");
            valid = false;
        } else if (name.matches(".*\\d.*")) {
            e1.setError("Name cannot contain digits");
            valid = false;
        } else {
            e1.setError(null);
        }


        // Validate contact number
        if (TextUtils.isEmpty(contact)) {
            e3.setError("Contact number is required");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(contact) || contact.length() != 10) {
            e3.setError("Invalid contact number. Contact number should have 10 digits.");
            valid = false;
        } else {
            e3.setError(null);
        }

        return valid;
    }

    // Save Data to Firebase Realtime Database
    private void saveDataToFirebase() {
        String name = e1.getText().toString().trim();
        String contact = e3.getText().toString().trim();

        // Create a unique key for the user
        String userId = contact.replaceAll("\\s+", "_").toLowerCase();

        // Create HOD object
        CR cr= new CR(name,contact);

        // Save HOD object to Firebase Database
        mDatabase.child(userId).setValue(cr)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(Chief_reg.this, "Registration Successful", Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(Chief_reg.this, chiefRector.class);
                            intent.putExtra("contact", contact); // Pass contact to next activity
                            startActivity(intent);
                        } else {
                            Toast.makeText(Chief_reg.this, "Registration Failed", Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    // Optional: Method to clear input fields after successful registration

}

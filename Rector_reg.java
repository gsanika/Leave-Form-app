package com.example.pproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pproject.RectorActivity;import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Rector_reg extends AppCompatActivity {

    private EditText e1, e2, e3;
    private RadioGroup r1;
    private Button b1;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rector_reg);

        e1 = findViewById(R.id.redt1);
        e2 = findViewById(R.id.redt2);
        e3 = findViewById(R.id.redt3);
        r1 = findViewById(R.id.rg);
        b1 = findViewById(R.id.rbtn);

        // Initialize Firebase Database
        mDatabase = FirebaseDatabase.getInstance().getReference().child("Rector");

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    saveDataToFirebase();
                } else {
                    Toast.makeText(Rector_reg.this, "Fill all Information Correctly", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private boolean validateForm() {
        boolean valid = true;

        String name = e1.getText().toString().trim();
        String hostelNo = e2.getText().toString().trim();
        String contact = e3.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            e1.setError("Name is required.");
            valid = false;
        } else if (name.matches(".*\\d.*")) {
            e1.setError("Name cannot contain digits.");
            valid = false;
        } else {
            e1.setError(null);
        }

        if (TextUtils.isEmpty(hostelNo)) {
            e2.setError("Hostel No is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(hostelNo) || hostelNo.length() != 1) {
            e2.setError("Invalid hostel number. Hostel number must be 1, 2, or 3.");
            valid = false;
        } else {
            e2.setError(null);
        }

        if (TextUtils.isEmpty(contact)) {
            e3.setError("Contact is required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(contact) || contact.length() != 10) {
            e3.setError("Invalid contact number. Contact number should have 10 digits.");
            valid = false;
        } else {
            e3.setError(null);
        }

        return valid;
    }

    private void saveDataToFirebase() {
        String name = e1.getText().toString().trim();
        String hostelNo = e2.getText().toString().trim();
        String contact = e3.getText().toString().trim();
        RadioButton selectedRadioButton = findViewById(r1.getCheckedRadioButtonId());
        String hostelType = selectedRadioButton == null ? "" : selectedRadioButton.getText().toString();

        // Create a new Rector object
        Rector rector = new Rector(name, hostelNo, contact, hostelType);

        // Save the user under the "Rector" node with the contact as the document ID
        mDatabase.child(contact).setValue(rector).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    Toast.makeText(Rector_reg.this, "Registration Successful", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(Rector_reg.this, RectorActivity.class);
                    intent.putExtra("contact", contact); // Pass contact to next activity
                    startActivity(intent);
                } else {
                    Toast.makeText(Rector_reg.this, "Registration Failed", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}

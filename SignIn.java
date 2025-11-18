package com.example.pproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pproject.Stud_reg;import com.example.pproject.Users;import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignIn extends AppCompatActivity {

    private EditText e1, e2;
    private ImageView showPasswordToggle;
    private DatabaseReference databaseReference;
    String contact;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signin);

        e1 = findViewById(R.id.signe1); // Email
        e2 = findViewById(R.id.signe2); // Password
        showPasswordToggle = findViewById(R.id.signi1);

        databaseReference = FirebaseDatabase.getInstance().getReference().child("Users");

        showPasswordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (e2.getTransformationMethod() == null) {
                    e2.setTransformationMethod(new android.text.method.PasswordTransformationMethod());
                    showPasswordToggle.setImageResource(R.drawable.img); // Change image to hide password icon
                } else {
                    e2.setTransformationMethod(null);
                    showPasswordToggle.setImageResource(R.drawable.img_2); // Change image to show password icon
                }
                // Move cursor to end of text
                e2.setSelection(e2.getText().length());
            }
        });

        Button b1 = findViewById(R.id.signb1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = e1.getText().toString().trim();
                String password = e2.getText().toString().trim();

                if (validateForm()) {
                    loginUser(email,password);

                    // Check if user already exists
                    checkUserExists(email, password);
                } else {
                    Toast.makeText(SignIn.this, "Failed to login user.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    // Validate form fields
    private boolean validateForm() {
        boolean valid = true;

        String contact = e1.getText().toString().trim();
        String password = e2.getText().toString().trim();

        if (TextUtils.isEmpty(contact)) {
            e1.setError("Contact number should be required.");
            valid = false;
        } else if (!TextUtils.isDigitsOnly(contact) || contact.length() != 10) {
            e1.setError("Invalid contact number. Contact number should have 10 digits.");
            valid = false;
        } else {
            e1.setError(null);
        }

        if (TextUtils.isEmpty(password)) {
            e2.setError("Password is required.");
            return false;
        } else {
            e2.setError(null);
        }

        return true;
    }

    // Validate email using regex pattern
    private boolean isValidEmail(String email) {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    // Check if user exists and handle registration/login
    private void checkUserExists(final String contact, final String password) {
        databaseReference.child(contact.replace(".", ",")).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // User exists, proceed with login
                    Users existingUser = dataSnapshot.getValue(Users.class);
                    if (existingUser != null && existingUser.getPassword().equals(password)) {
                        loginUser(contact, password);
                    } else {
                        Toast.makeText(SignIn.this, "Incorrect password.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // User does not exist, register new user
                    registerUser(contact, password);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(SignIn.this, "Database error: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Register user to Firebase Realtime Database
    private void registerUser(String contact, String password) {
        Users user = new Users(contact, password);

        databaseReference.child(contact.replace(".", ",")).setValue(user)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            e1.setText("");
                            e2.setText("");
                            Toast.makeText(SignIn.this, "User registered successfully.", Toast.LENGTH_SHORT).show();
                            // Open corresponding activity based on user type
                            loginUser(contact, password);
                        } else {
                            Toast.makeText(SignIn.this, "Failed to store user data.", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    // Handle user login and redirect to corresponding activity
    private void loginUser(String contact, String password) {

        if (contact.equals("1212121212") && password.equals("cr")) {
            CRReg();
        } else if (contact.equals("1111111111") && password.equals("rc1") ||
                contact.equals("2222222222") && password.equals("rc2")) {
            RectorReg();
        } else {
            StudentReg();
        }
    }

    private void CRReg() {
        Intent intent = new Intent(SignIn.this, Chief_reg.class);
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }

    private void RectorReg() {
        Intent intent = new Intent(SignIn.this, Rector_reg.class);
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }


    private void StudentReg() {
        Intent intent = new Intent(SignIn.this, Stud_reg.class);
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }
}

package com.example.pproject;

import android.annotation.SuppressLint;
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

import com.example.pproject.SignIn;import com.example.pproject.StudentActivity;import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class register extends AppCompatActivity {

    private EditText e1, e2;
    private ImageView showPasswordToggle;
    private DatabaseReference databaseReference;
    String contact;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        e1 = findViewById(R.id.rege1);
        e2 = findViewById(R.id.rege2); // Password
        showPasswordToggle = findViewById(R.id.regi1);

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

        Button b1 = findViewById(R.id.regb1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = e1.getText().toString().trim();
                String password = e2.getText().toString().trim();

                if (validateForm()) {
                    checkUserExistence(email, password);
                    Toast.makeText(register.this, "Successful to login user.", Toast.LENGTH_LONG).show();

                } else {
                    Toast.makeText(register.this, "Failed to login user.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    private boolean validateForm() {
        boolean valid = true;

        contact = e1.getText().toString().trim();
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

    // Check if user exists in Firebase Realtime Database
    private void checkUserExistence(final String contact, final String password) {
        databaseReference.child(contact.replace(".", ",")).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // User exists, check password
                    String storedPassword = dataSnapshot.child("password").getValue(String.class);
                    if (storedPassword != null && storedPassword.equals(password)) {
                        if (contact.equals("1212121212") && password.equals("cr")) {
                            CRReg();
                        } else if (contact.equals("1111111111") && password.equals("rc1") ||
                                contact.equals("2222222222") && password.equals("rc2")) {
                            RectorReg();
                        } else {
                            StudentReg();
                        }
                    } else {
                        Toast.makeText(register.this, "Incorrect password", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(register.this, "User is not registered", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(register.this, "Failed to read data", Toast.LENGTH_SHORT).show();
            }
        });
    }
   public void OpenSignin(View v)
   {
     Intent i=new Intent(register.this,SignIn.class);
     startActivity(i);
  }
    private void CRReg() {
        Intent intent = new Intent(register.this, chiefRector.class);
        intent.putExtra("userRole", "HOD"); // Or "Rector" or "Chief Rector"
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }

    private void RectorReg() {
        Intent intent = new Intent(register.this, RectorActivity.class);
        intent.putExtra("userRole", "Rector");
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }


    private void StudentReg() {
        Intent intent = new Intent(register.this, StudentActivity.class);
        intent.putExtra("contact",contact);
        startActivity(intent);
        finish(); // Close login activity
    }
}

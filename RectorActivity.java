package com.example.pproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class RectorActivity extends AppCompatActivity {
    String userContact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.rector);

        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");
    }
    public void profileOpen(View v)
    {
        Intent i=new Intent(RectorActivity.this,RectorProfile.class);
        i.putExtra("contact",userContact);

        startActivity(i);
    }
    public void Rleave(View v)
    {
        Intent i=new Intent(RectorActivity.this,LeaveActivity.class);
        i.putExtra("userRole","Rector");
        i.putExtra("contact",userContact);
        startActivity(i);
    }

    public void logOut(View v) {
        // Clear any saved user data (e.g., shared preferences)
        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear(); // Clear all stored data
        editor.apply(); // Apply changes

        // Display a logout message
        Toast.makeText(RectorActivity.this, "Logout successfully", Toast.LENGTH_LONG).show();

        // Redirect to the register screen and clear the activity stack
        Intent intent = new Intent(RectorActivity.this, register.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);

        // Finish the current activity
        finish();
    }

    public void listOpen(View v) {
        Intent i = new Intent(RectorActivity.this, slist.class);
        i.putExtra("contact", userContact); // Pass user contact if required
        startActivity(i);
        Toast.makeText(this, "Opening Student List", Toast.LENGTH_SHORT).show(); // Debug message
    }

}
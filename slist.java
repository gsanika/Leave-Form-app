package com.example.pproject;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class slist extends AppCompatActivity {

    private RecyclerView recyclerView;
    private slistAdapter adapter;
    private List<studentlist> studentsList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.slist_recycler);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize the list of students
        studentsList = new ArrayList<>();

        // Set up the adapter
        adapter = new slistAdapter(studentsList);
        recyclerView.setAdapter(adapter);

        // Firebase Realtime Database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("StudentLeaves");

        // Fetch data from Firebase Realtime Database
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                studentsList.clear();  // Clear previous data

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    studentlist student = snapshot.getValue(studentlist.class);

                    // Check if the student's status is "Approved by Rector"
                    if (student != null && student.getStatus() != null && student.getStatus().equals("Approved by Rector")) {
                        studentsList.add(student);  // Add student to list if status is "Approved by Rector"
                    }
                }

                Log.d("FirebaseData", "Approved Students List Size: " + studentsList.size());

                // Update the adapter with the new data
                adapter.updateData(studentsList);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.e("FirebaseError", "Error retrieving data: " + databaseError.getMessage());
                Toast.makeText(slist.this, "Failed to load data.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

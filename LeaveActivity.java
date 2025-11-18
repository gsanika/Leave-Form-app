package com.example.pproject;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class LeaveActivity extends AppCompatActivity implements LeaveAdapter.OnLeaveRequestActionListener {

    private RecyclerView recyclerView;
    private LeaveAdapter leaveAdapter;
    private List<Leaves> leavesList;

    private static final String TAG = "LeaveActivity";
    private DatabaseReference databaseRef;
    private String userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leave);

        recyclerView = findViewById(R.id.rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        leavesList = new ArrayList<>();
        leaveAdapter = new LeaveAdapter(leavesList, LeaveActivity.this);
        recyclerView.setAdapter(leaveAdapter);

        userRole = getIntent().getStringExtra("userRole");

        databaseRef = FirebaseDatabase.getInstance().getReference().child("StudentLeaves");

        fetchLeaveRequestsFromFirebase();
    }

    private void fetchLeaveRequestsFromFirebase() {
        databaseRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                leavesList.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Leaves leaves = snapshot.getValue(Leaves.class);
                    if (leaves != null && shouldShowLeaveRequest(leaves)) {
                        leaves.setName(snapshot.getKey()); // Firebase key
                        leavesList.add(leaves);
                    }
                }
                leaveAdapter.notifyDataSetChanged();
                Log.d(TAG, "Leave requests fetched: " + leavesList.size());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e(TAG, "Error fetching leave requests: " + databaseError.getMessage());
            }
        });
    }

    private boolean shouldShowLeaveRequest(Leaves leaves) {
        switch (userRole) {
            case "Rector":
                return "Approved by CR".equals(leaves.getStatus());
            case "Chief Rector":
                return leaves.getStatus() == null;
            default:
                return false;
        }
    }

    @Override
    public void onApproveClicked(Leaves leaves) {
        String status = "";
        if ("Chief Rector".equals(userRole)) {
            status = "Approved by CR";
        } else if ("Rector".equals(userRole)) {
            status = "Approved by Rector";
        }

        // Save status and approval date
        String firebaseKey = leaves.getName(); // Key from Firebase
        DatabaseReference leaveRef = databaseRef.child(firebaseKey);

        Map<String, Object> updates = new HashMap<>();
        updates.put("status", status);
        updates.put("approvalDate", getTodayDate());

        leaveRef.updateChildren(updates)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(LeaveActivity.this, "Leave request approved", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(LeaveActivity.this, "Failed to update leave request in Firebase: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public void onRejectClicked(Leaves leaves) {
        String firebaseKey = leaves.getName();
        leaves.setStatus("Rejected");

        databaseRef.child(firebaseKey).setValue(leaves)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(LeaveActivity.this, "Leave request rejected", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(LeaveActivity.this, "Failed to reject leave request: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private String getTodayDate() {
        return new SimpleDateFormat("dd-MM-yyyy", Locale.US).format(Calendar.getInstance().getTime());
    }
}

package com.example.pproject;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

public class RectorProfile extends AppCompatActivity {


    private static final int PICK_IMAGE_REQUEST = 1;

    private ImageView profileImageView;
    private TextView Name, hostel_no, ContactNo, hostel_type;
    private Button uploadImageButton, updateDataButton;
    private Uri imageUri;

    private DatabaseReference databaseReference;
    private StorageReference storageReference;
    private String userContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rector_profile);

        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");

        profileImageView = findViewById(R.id.profile);
        Name = findViewById(R.id.rname);
        hostel_no = findViewById(R.id.rhostel_no);
        ContactNo = findViewById(R.id.rcontact_no);
        hostel_type = findViewById(R.id.rhostel_type);
        uploadImageButton = findViewById(R.id.ri1);
        updateDataButton = findViewById(R.id.ri2);

        // Database reference to the specific rector's node
        databaseReference = FirebaseDatabase.getInstance().getReference("Rector").child(userContact);
        storageReference = FirebaseStorage.getInstance().getReference("profileImages").child(userContact);

        fetchData(); // Method to fetch data from Firebase

        uploadImageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileChooser();
            }
        });

        updateDataButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uploadImage();
            }
        });
    }

    private void openFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            profileImageView.setImageURI(imageUri);
        }
    }

    private void uploadImage() {
        if (imageUri != null) {
            storageReference.putFile(imageUri)
                    .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            storageReference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                @Override
                                public void onSuccess(Uri uri) {
                                    databaseReference.child("profileImage").setValue(uri.toString());
                                    Toast.makeText(RectorProfile.this, "Upload successful", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(RectorProfile.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        } else {
            Toast.makeText(this, "No file selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchData() {
        // Fetch data from Firebase
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Retrieve data from snapshot
                    String name = snapshot.child("name").getValue(String.class);
                    String hostelNo = snapshot.child("hostelNo").getValue(String.class);
                    String contactNo = snapshot.child("contact").getValue(String.class);
                    String hosteltype = snapshot.child("hostelType").getValue(String.class);
                    String profileImage = snapshot.child("profileImage").getValue(String.class);

                    // Update UI with fetched data
                    Name.setText("Name: " + name);
                    ContactNo.setText("Contact No: " + contactNo);
                    hostel_no.setText("Hostel No: " + hostelNo);
                    hostel_type.setText("Hostel Type: " + hosteltype);

                    // Load profile image if available
                    if (profileImage != null) {
                        Picasso.get().load(profileImage).into(profileImageView);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(RectorProfile.this, "Failed to read value: " + error.toException(), Toast.LENGTH_LONG).show();
            }
        });
    }
}

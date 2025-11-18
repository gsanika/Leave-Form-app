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

public class Profile extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private ImageView profileImageView;
    private TextView nm, dept, rollno, HostelNo, roomno, vlg, Email, Contact1, Contact2;
    private Button uploadImageButton, updateDataButton;
    private Uri imageUri;

    private DatabaseReference databaseReference;
    private StorageReference storageReference;
    String userContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);
        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");

        profileImageView = findViewById(R.id.profile);
        nm = findViewById(R.id.sname);
        dept = findViewById(R.id.sdept);
        rollno = findViewById(R.id.sroll_no);
        HostelNo = findViewById(R.id.shostel_no);
        roomno = findViewById(R.id.sroom_no);
        vlg = findViewById(R.id.svillage);
        Email = findViewById(R.id.semail);
        Contact1 = findViewById(R.id.scontact_no1);
        Contact2 = findViewById(R.id.scontact_no2);
        uploadImageButton = findViewById(R.id.si1);
        updateDataButton = findViewById(R.id.si2);

        databaseReference = FirebaseDatabase.getInstance().getReference("Student").child(userContact);
        storageReference = FirebaseStorage.getInstance().getReference("profileImages").child(userContact);

        fetchData();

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
                                    Toast.makeText(Profile.this, "Upload successful", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(Profile.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        } else {
            Toast.makeText(this, "No file selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchData() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String name = snapshot.child("name").getValue(String.class);
                    String department = snapshot.child("dept").getValue(String.class);
                    String rollNo = snapshot.child("rollno").getValue(String.class);
                    String hostelNo = snapshot.child("hostelno").getValue(String.class);
                    String roomNo = snapshot.child("roomno").getValue(String.class);
                    String village = snapshot.child("village").getValue(String.class);
                    String email = snapshot.child("email").getValue(String.class);
                    String contact1 = snapshot.child("contact1").getValue(String.class);
                    String contact2 = snapshot.child("contact2").getValue(String.class);
                    String profileImage = snapshot.child("profileImage").getValue(String.class);

                    nm.setText("Name: " + name);
                    dept.setText("Department: " + department);
                    rollno.setText("Roll No: " + rollNo);
                    HostelNo.setText("Hostel No: " + hostelNo);
                    roomno.setText("Room No: " + roomNo);
                    vlg.setText("Village: " + village);
                    Email.setText("Email: " + email);
                    Contact1.setText("Contact No1: " + contact1);
                    Contact2.setText("Contact No2: " + contact2);

                    if (profileImage != null) {
                        Picasso.get().load(profileImage).into(profileImageView);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(Profile.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

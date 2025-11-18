package com.example.pproject;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class leave extends AppCompatActivity {

    private static final String TAG = "LeaveActivity";

    private DatabaseReference databaseReference;
    private String userContact;

    EditText subject, village, ldays, ldate, rdate;
    TextView t1, t2, t3;
    Button submit;
    Calendar leaveCalendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leave);

        Intent intent = getIntent();
        userContact = intent.getStringExtra("contact");
        databaseReference = FirebaseDatabase.getInstance().getReference("StudentLeaves");

        subject = findViewById(R.id.lsubject);
        village = findViewById(R.id.lvillage);
        ldays = findViewById(R.id.lnoOfDays);
        t1 = findViewById(R.id.lname1);
        t2 = findViewById(R.id.lt3);
        t3 = findViewById(R.id.lt6);
        ldate = findViewById(R.id.lstart);
        rdate = findViewById(R.id.lend);
        submit = findViewById(R.id.lsubmit);

        leaveCalendar = Calendar.getInstance();

        ldate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(ldate, leaveCalendar);
            }
        });

        // When user enters number of days
        ldays.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateReturnDate();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        fetchData();

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitLeaveRequest();
            }
        });
    }

    private void fetchData() {
        DatabaseReference studentReference = FirebaseDatabase.getInstance().getReference("Student").child(userContact);
        studentReference.get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (task.isSuccessful() && task.getResult().exists()) {
                    String name = task.getResult().child("name").getValue(String.class);
                    String contact = task.getResult().child("contact1").getValue(String.class);
                    String hostelNo = task.getResult().child("hostelno").getValue(String.class);

                    t1.setText(name);
                    t2.setText(contact);
                    t3.setText(hostelNo);
                } else {
                    Log.e(TAG, "Fetching data failed", task.getException());
                    Toast.makeText(leave.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void showDatePickerDialog(final EditText dateField, final Calendar calendar) {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, monthOfYear);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                updateDateField(dateField, calendar);
                updateReturnDate();
            }
        };

        DatePickerDialog datePickerDialog = new DatePickerDialog(leave.this, dateSetListener,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    private void updateDateField(EditText dateField, Calendar calendar) {
        String dateFormat = "dd-MM-yyyy";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat, Locale.US);
        dateField.setText(simpleDateFormat.format(calendar.getTime()));
    }

    private void updateReturnDate() {
        String daysStr = ldays.getText().toString().trim();
        if (!daysStr.isEmpty() && !ldate.getText().toString().trim().isEmpty()) {
            try {
                int numDays = Integer.parseInt(daysStr);
                if (numDays < 1) {
                    rdate.setText("");
                    return;
                }

                Calendar returnCal = (Calendar) leaveCalendar.clone();
                returnCal.add(Calendar.DAY_OF_MONTH, numDays - 1); // include both days

                String dateFormat = "dd-MM-yyyy";
                SimpleDateFormat sdf = new SimpleDateFormat(dateFormat, Locale.US);
                rdate.setText(sdf.format(returnCal.getTime()));

            } catch (NumberFormatException e) {
                Log.e(TAG, "Invalid number format for leave days");
                rdate.setText("");
            }
        } else {
            rdate.setText("");
        }
    }

    private void submitLeaveRequest() {
        String name = t1.getText().toString().trim();
        String subjectText = subject.getText().toString().trim();
        String contact = t2.getText().toString().trim();
        String hostelNo = t3.getText().toString().trim();
        String villageText = village.getText().toString().trim();
        String daysText = ldays.getText().toString().trim();
        String startDate = ldate.getText().toString().trim();
        String endDate = rdate.getText().toString().trim();

        if (name.isEmpty() || subjectText.isEmpty() || contact.isEmpty() || hostelNo.isEmpty() ||
                villageText.isEmpty() || daysText.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String initialStatus = "Pending";

        LeaveRequest leaveRequest = new LeaveRequest(name, subjectText, hostelNo, contact, villageText, startDate, endDate, initialStatus);

        saveDataToFirebase(leaveRequest);
    }

    private void saveDataToFirebase(LeaveRequest leaveRequest) {
        databaseReference.child(leaveRequest.getName()).setValue(leaveRequest)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(leave.this, "Form Submitted Successfully", Toast.LENGTH_LONG).show();
                            clearFields();
                        } else {
                            Toast.makeText(leave.this, "Form Submission Failed", Toast.LENGTH_LONG).show();
                            Log.e(TAG, "Failed to submit form", task.getException());
                        }
                    }
                });
    }

    private void clearFields() {
        subject.setText("");
        village.setText("");
        ldays.setText("");
                ldate.setText("");
        rdate.setText("");
    }
}

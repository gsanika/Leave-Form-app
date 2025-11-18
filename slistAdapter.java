package com.example.pproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class slistAdapter extends RecyclerView.Adapter<slistAdapter.ViewHolder> {

    private List<studentlist> studentsList;

    public slistAdapter(List<studentlist> studentsList) {
        this.studentsList = studentsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.slist, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        studentlist student = studentsList.get(position);

        holder.studentName.setText("Name: " + student.getName());
        holder.contact.setText("Contact: " + student.getContact());
        holder.hostelNo.setText("Hostel No: " + student.getHostelNo());
        holder.leaveDate.setText("Leave Date: " + student.getLeaveDate());
        holder.returnDate.setText("Return Date: " + student.getReturnDate());

        // DELETE BUTTON: Remove from Firebase and screen
        holder.deleteButton.setOnClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION) {
                String leaveDate = student.getLeaveDate();

                FirebaseDatabase.getInstance().getReference("LeaveRequests")
                        .child(leaveDate)
                        .removeValue();

                removeItemAtPosition(adapterPosition);
                Toast.makeText(holder.itemView.getContext(),
                        "Request permanently deleted", Toast.LENGTH_SHORT).show();
            }
        });

        // CONFIRM BUTTON: Save to Leaves and remove from Firebase and screen
        holder.confirmButton.setOnClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION) {
                String name = student.getName();
                String hostelNo = student.getHostelNo();
                String leaveDate = student.getLeaveDate();

                if (hostelNo != null && !hostelNo.isEmpty() && name != null && !name.isEmpty()) {
                    String section = "GH" + hostelNo;

                    // Sanitize Firebase key
                    String sanitizedName = name.replace(".", "_")
                            .replace("#", "_")
                            .replace("$", "_")
                            .replace("[", "_")
                            .replace("]", "_")
                            .replace("/", "_");

                    DatabaseReference leavesRef = FirebaseDatabase.getInstance()
                            .getReference("Leaves").child(section).child(sanitizedName);

                    leavesRef.setValue(name)
                            .addOnSuccessListener(aVoid -> {
                                FirebaseDatabase.getInstance().getReference("LeaveRequests")
                                        .child(leaveDate)
                                        .removeValue();

                                removeItemAtPosition(adapterPosition);
                                Toast.makeText(holder.itemView.getContext(),
                                        "Confirmed and moved to " + section, Toast.LENGTH_SHORT).show();
                            })
                            .addOnFailureListener(e -> Toast.makeText(holder.itemView.getContext(),
                                    "Failed to confirm: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                } else {
                    Toast.makeText(holder.itemView.getContext(),
                            "Missing name or hostel number", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void removeItemAtPosition(int position) {
        if (position >= 0 && position < studentsList.size()) {
            studentsList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, studentsList.size());
        }
    }

    @Override
    public int getItemCount() {
        return studentsList != null ? studentsList.size() : 0;
    }

    public void updateData(List<studentlist> newStudentsList) {
        this.studentsList = newStudentsList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView studentName, contact, hostelNo, leaveDate, returnDate;
        public Button deleteButton, confirmButton;

        public ViewHolder(View view) {
            super(view);
            studentName = view.findViewById(R.id.sstudent_name);
            contact = view.findViewById(R.id.scontact);
            hostelNo = view.findViewById(R.id.shostel_no);
            leaveDate = view.findViewById(R.id.sleave_date);
            returnDate = view.findViewById(R.id.sreturn_date);
            deleteButton = view.findViewById(R.id.btn_delete);
            confirmButton = view.findViewById(R.id.btn_confirm);
        }
    }
}

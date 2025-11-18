package com.example.pproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LeaveAdapter extends RecyclerView.Adapter<LeaveAdapter.ViewHolder> {

    private List<Leaves> leavesList;
    private OnLeaveRequestActionListener listener;

    // Constructor to initialize the adapter with the list and listener
    public LeaveAdapter(List<Leaves> leavesList, OnLeaveRequestActionListener listener) {
        this.leavesList = leavesList;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recyclerview, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Leaves leave = leavesList.get(position);

        holder.studentName.setText("Name: " + leave.getName());
        holder.contact.setText("Contact: " + leave.getContact());
        holder.hostelNo.setText("Hostel No: " + leave.getHostelNo());
        holder.leaveDate.setText("Leave Date: " + leave.getLeaveDate());
        holder.returnDate.setText("Return Date: " + leave.getReturnDate());
        holder.subject.setText("Subject: " + leave.getSubject());
        holder.village.setText("Village: " + leave.getVillage());

        // Set up the button listeners
        holder.approveButton.setOnClickListener(v -> listener.onApproveClicked(leave));
        holder.rejectButton.setOnClickListener(v -> listener.onRejectClicked(leave));
    }

    @Override
    public int getItemCount() {
        return leavesList != null ? leavesList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView studentName, contact, hostelNo, leaveDate, returnDate, subject, village;
        public View approveButton, rejectButton;

        public ViewHolder(View view) {
            super(view);
            studentName = view.findViewById(R.id.student_name);
            contact = view.findViewById(R.id.contact);
            hostelNo = view.findViewById(R.id.hostel_no);
            leaveDate = view.findViewById(R.id.leave_date);
            returnDate = view.findViewById(R.id.return_date);
            subject = view.findViewById(R.id.subject);
            village = view.findViewById(R.id.village);
            approveButton = view.findViewById(R.id.approve_button);
            rejectButton = view.findViewById(R.id.reject_button);
        }
    }

    // Define the interface for handling actions in the LeaveActivity
    public interface OnLeaveRequestActionListener {
        void onApproveClicked(Leaves leaves);
        void onRejectClicked(Leaves leaves);
    }
}

package com.example.skillswap;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying exchange requests with Accept/Reject functionality
 */
public class RequestsAdapter extends RecyclerView.Adapter<RequestsAdapter.RequestViewHolder> {

    private Context context;
    private List<Request> requestList;
    private Helper dbHelper;

    public RequestsAdapter(Context context, List<Request> requestList) {
        this.context = context;
        this.requestList = requestList != null ? requestList : new ArrayList<>();
        this.dbHelper = new Helper(context);
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.activity_request_item, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        Request request = requestList.get(position);
        UserSession session = UserSession.getInstance();

        holder.tvSkillName.setText(request.getSkillName());
        holder.tvPartner.setText("With: " + request.getPartnerName());
        holder.tvDateTime.setText("📅 " + (request.getDateTime() != null ? request.getDateTime() : "Not specified"));

        String status = request.getStatus() != null ? request.getStatus() : "Pending";
        holder.tvStatus.setText(status);

        String currentEmail = session.getEmail() != null ? session.getEmail().trim().toLowerCase() : "";
        String ownerEmail = request.getOwnerEmail() != null ? request.getOwnerEmail().trim().toLowerCase() : "";

        boolean isOwner = currentEmail.equals(ownerEmail);

        // Show Accept/Reject buttons only for the skill owner when status is Pending
        if (isOwner && "Pending".equals(status)) {
            holder.layoutButtons.setVisibility(View.VISIBLE);
        } else {
            holder.layoutButtons.setVisibility(View.GONE);
        }

        holder.btnAccept.setOnClickListener(v -> {
            dbHelper.updateRequestStatus(request.getId(), "Accepted");
            Toast.makeText(context, "Request Accepted!", Toast.LENGTH_SHORT).show();
            refreshActivity();
        });

        holder.btnReject.setOnClickListener(v -> {
            dbHelper.updateRequestStatus(request.getId(), "Rejected");
            Toast.makeText(context, "Request Rejected", Toast.LENGTH_SHORT).show();
            refreshActivity();
        });

        // Change status color
        switch (status) {
            case "Accepted":
                holder.tvStatus.setBackgroundColor(0xFF00C853);
                break;
            case "Rejected":
                holder.tvStatus.setBackgroundColor(0xFFF44336);
                break;
            default:
                holder.tvStatus.setBackgroundColor(0xFFFF9800);
                break;
        }
    }

    private void refreshActivity() {
        if (context instanceof MyRequestsActivity) {
            ((MyRequestsActivity) context).refreshRequests();
        }
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView tvSkillName, tvPartner, tvDateTime, tvStatus;
        LinearLayout layoutButtons;
        Button btnAccept, btnReject;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSkillName = itemView.findViewById(R.id.tvSkillName);
            tvPartner = itemView.findViewById(R.id.tvPartner);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            layoutButtons = itemView.findViewById(R.id.layoutButtons);
            btnAccept = itemView.findViewById(R.id.btnAccept);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}
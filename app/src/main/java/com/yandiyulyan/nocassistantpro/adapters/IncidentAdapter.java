package com.yandiyulyan.nocassistantpro.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yandiyulyan.nocassistantpro.R;
import com.yandiyulyan.nocassistantpro.models.Incident;

import android.content.Intent;
import com.yandiyulyan.nocassistantpro.activities.EditIncidentActivity;

import java.util.List;

public class IncidentAdapter extends RecyclerView.Adapter<IncidentAdapter.ViewHolder> {

    private List<Incident> incidentList;

    public IncidentAdapter(List<Incident> incidentList) {
        this.incidentList = incidentList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTicketId, tvCustomer, tvSeverity, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTicketId = itemView.findViewById(R.id.tvTicketId);
            tvCustomer = itemView.findViewById(R.id.tvCustomer);
            tvSeverity = itemView.findViewById(R.id.tvSeverity);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_incident, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Incident incident = incidentList.get(position);

        holder.tvTicketId.setText(incident.getTicketId());
        holder.tvCustomer.setText(incident.getCustomer());

        // Severity
        String severity = incident.getSeverity();

        holder.tvSeverity.setText(severity);

        if (severity.equalsIgnoreCase("Critical")) {

            holder.tvSeverity.setBackgroundResource(
                    R.drawable.bg_severity_critical);

        } else if (severity.equalsIgnoreCase("Major")) {

            holder.tvSeverity.setBackgroundResource(
                    R.drawable.bg_severity_major);

        } else if (severity.equalsIgnoreCase("Minor")) {

            holder.tvSeverity.setBackgroundResource(
                    R.drawable.bg_severity_minor);

        }

        // Status
        String status = incident.getStatus();

        holder.tvStatus.setText(status);

        if (status.equalsIgnoreCase("Open")) {

            holder.tvStatus.setBackgroundResource(
                    R.drawable.bg_status_open);

        } else if (status.equalsIgnoreCase("Resolved")) {

            holder.tvStatus.setBackgroundResource(
                    R.drawable.bg_status_resolved);

        }

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    EditIncidentActivity.class);

            intent.putExtra("id", incident.getId());
            intent.putExtra("ticketId", incident.getTicketId());
            intent.putExtra("customer", incident.getCustomer());
            intent.putExtra("severity", incident.getSeverity());
            intent.putExtra("rootCause", incident.getRootCause());
            intent.putExtra("actionTaken", incident.getActionTaken());
            intent.putExtra("status", incident.getStatus());
            intent.putExtra("date", incident.getDate());

            v.getContext().startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return incidentList.size();
    }

}
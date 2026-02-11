package com.example.testapp;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.ViewHolder> {

    private ArrayList<EventInfo> eventHistory;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());

    public EventAdapter(ArrayList<EventInfo> eventHistory) {
        this.eventHistory = eventHistory;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EventInfo event = eventHistory.get(position);

        // Set event type badge with color
        holder.eventTypeBadge.setText(event.eventType);
        int backgroundColor;
        if (event.eventType.equals("HARDWARE")) {
            backgroundColor = Color.parseColor("#2196F3"); // Blue
        } else if (event.eventType.equals("KEYBOARD")) {
            backgroundColor = Color.parseColor("#4CAF50"); // Green
        } else { // TOUCH
            backgroundColor = Color.parseColor("#FF9800"); // Orange
        }
        holder.eventTypeBadge.setBackgroundColor(backgroundColor);

        // Set code and name
        holder.eventCodeName.setText("Code: " + event.code + " - " + event.name);

        // Set action
        holder.eventAction.setText("Action: " + event.action);

        // Set timestamp
        String formattedTime = timeFormat.format(new Date(event.timestamp));
        holder.eventTimestamp.setText(formattedTime);

        // Set extra info (hide if empty)
        if (event.extraInfo != null && !event.extraInfo.isEmpty()) {
            holder.eventExtra.setVisibility(View.VISIBLE);
            holder.eventExtra.setText(event.extraInfo);
        } else {
            holder.eventExtra.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return eventHistory.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView eventTypeBadge;
        TextView eventCodeName;
        TextView eventAction;
        TextView eventTimestamp;
        TextView eventExtra;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            eventTypeBadge = itemView.findViewById(R.id.eventTypeBadge);
            eventCodeName = itemView.findViewById(R.id.eventCodeName);
            eventAction = itemView.findViewById(R.id.eventAction);
            eventTimestamp = itemView.findViewById(R.id.eventTimestamp);
            eventExtra = itemView.findViewById(R.id.eventExtra);
        }
    }
}

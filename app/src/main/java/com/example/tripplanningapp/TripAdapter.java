package com.example.tripplanningapp;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private List<Trip> trips;
    private List<Trip> tripsFiltered;
    private OnTripClickListener listener;
    public interface OnTripClickListener {
        void onTripClick(Trip trip);
        void onTripLongClick(Trip trip);
    }

    public TripAdapter(List<Trip> trips, OnTripClickListener listener) {
        this.trips = trips;
        this.tripsFiltered = new ArrayList<>(trips);
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = tripsFiltered.get(position);

        holder.tvDestination.setText(trip.getDestination());
        holder.tvDates.setText(trip.getStartDate() + " - " + trip.getEndDate());
        holder.tvPriority.setText("Priority: " + trip.getPriority());
        holder.tvBudget.setText("$" + String.format("%.2f", trip.getEstimatedBudget()));

        String priority = trip.getPriority();

        if (priority.equals("High")) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFEBEE"));
        } else if (priority.equals("Medium")) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFF4EB"));
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9"));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTripClick(trip);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onTripLongClick(trip);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return tripsFiltered != null ? tripsFiltered.size() : 0;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
        this.tripsFiltered = new ArrayList<>(trips);
        notifyDataSetChanged();
    }

    public void filter(String searchText) {
        tripsFiltered.clear();
        if (searchText == null || searchText.trim().isEmpty()) {
            tripsFiltered.addAll(trips);
            notifyDataSetChanged();
            return;
        }
        String userSearch = searchText.toLowerCase().trim();

        for (int i = 0; i < trips.size(); i++) {
            Trip currentTrip = trips.get(i);

            String dest = currentTrip.getDestination().toLowerCase();
            if (dest.contains(userSearch)) {
                tripsFiltered.add(currentTrip);
                continue;
            }
            String desc = currentTrip.getDescription().toLowerCase();
            if (desc.contains(userSearch)) {
                tripsFiltered.add(currentTrip);
            }
        }
        notifyDataSetChanged();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvDestination, tvDates, tvPriority, tvBudget;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            tvDestination = itemView.findViewById(R.id.tvDestination);
            tvDates = itemView.findViewById(R.id.tvDates);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            tvBudget = itemView.findViewById(R.id.tvBudget);
        }
    }
}

package com.example.tripplanningapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements TripAdapter.OnTripClickListener {

    private RecyclerView recyclerView;
    private TripAdapter adapter;
    private TripManager tripManager;
    private EditText etSearch;
    private TextView tvNoTrips;
    private FloatingActionButton fabAdd;
    private List<Trip> trips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // INIT VIEWS
        recyclerView = findViewById(R.id.recyclerView);
        etSearch = findViewById(R.id.etSearch);
        tvNoTrips = findViewById(R.id.tvNoTrips);
        fabAdd = findViewById(R.id.fabAdd);

        // INIT T.M
        tripManager = new TripManager(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadTrips();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.filter(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // + BUTTON TO CREATE NEW TRIP
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditTripActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTrips();
    }

    private void loadTrips() {
        trips = tripManager.loadTrips();

        if (trips.isEmpty()) {
            tvNoTrips.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvNoTrips.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new TripAdapter(trips, this);
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public void onTripClick(Trip trip) {
        Intent intent = new Intent(MainActivity.this, TripDetailsActivity.class);
        intent.putExtra("TRIP_ID", trip.getId());
        startActivity(intent);
    }

    @Override
    public void onTripLongClick(Trip trip) {
        // SHOW OPTIONS OF THE TRIP , DELETE, EDIT , DETAILS
        new AlertDialog.Builder(this)
                .setTitle("Trip Options")
                .setMessage("What would you like to do with this trip?")
                .setPositiveButton("Edit", (dialog, which) -> {
                    Intent intent = new Intent(MainActivity.this, AddEditTripActivity.class);
                    intent.putExtra("TRIP_ID", trip.getId());
                    startActivity(intent);
                })
                .setNegativeButton("Delete", (dialog, which) -> {
                    confirmDelete(trip);
                })
                .setNeutralButton("View Details", (dialog, which) -> {
                    showTripDetails(trip);
                })
                .show();
    }

    private void confirmDelete(Trip trip) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Trip")
                .setMessage("Are you sure you want to delete this trip to " + trip.getDestination() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    tripManager.deleteTrip(trip.getId());
                    Toast.makeText(this, "Trip deleted", Toast.LENGTH_SHORT).show();
                    loadTrips();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showTripDetails(Trip trip) {
        String details = "Destination: " + trip.getDestination() + "\n\n" +
                "Dates: " + trip.getStartDate() + " to " + trip.getEndDate() + "\n\n" +
                "Priority: " + trip.getPriority() + "\n\n" +
                "Budget: $" + String.format("%.2f", trip.getEstimatedBudget()) + "\n\n" +
                "Transportation: " + trip.getTransportation() + "\n\n" +
                "Packed: " + (trip.isPacked() ? "Yes" : "No") + "\n\n" +
                "Accommodation Booked: " + (trip.isHasBookedAccommodation() ? "Yes" : "No") + "\n\n" +
                "Description: " + trip.getDescription();

        new AlertDialog.Builder(this)
                .setTitle("Trip Details")
                .setMessage(details)
                .setPositiveButton("OK", null)
                .show();
    }
}
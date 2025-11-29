package com.example.tripplanningapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class TripDetailsActivity extends AppCompatActivity {

    private TextView tvDetailDestination, tvDetailDates, tvDetailType, tvDetailPriority;
    private TextView tvDetailBudget, tvDetailTransport, tvDetailDescription;
    private TextView tvDetailPacked, tvDetailAccommodation;
    private Button btnEdit, btnDelete, btnBack;

    private TripManager tripManager;
    private Trip currentTrip;
    private String tripId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        // Initt views
        tvDetailDestination = findViewById(R.id.tvDetailDestination);
        tvDetailDates = findViewById(R.id.tvDetailDates);
        tvDetailPriority = findViewById(R.id.tvDetailPriority);
        tvDetailBudget = findViewById(R.id.tvDetailBudget);
        tvDetailTransport = findViewById(R.id.tvDetailTransport);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        tvDetailPacked = findViewById(R.id.tvDetailPacked);
        tvDetailAccommodation = findViewById(R.id.tvDetailAccommodation);

        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        tripManager = new TripManager(this);

        tripId = getIntent().getStringExtra("TRIP_ID");

        if (tripId != null) {
            loadTripDetails();
        } else {
            Toast.makeText(this, "Error loading trip", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnEdit.setOnClickListener(v -> editTrip());
        btnDelete.setOnClickListener(v -> confirmDelete());
        btnBack.setOnClickListener(v -> finish());
    }

    private void loadTripDetails() {
        currentTrip = tripManager.getTripById(tripId);

        if (currentTrip == null) {
            Toast.makeText(this, "Trip not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvDetailDestination.setText(currentTrip.getDestination());
        tvDetailDates.setText(currentTrip.getStartDate() + " to " + currentTrip.getEndDate());
        tvDetailPriority.setText("Priority: " + currentTrip.getPriority());
        tvDetailBudget.setText("Budget: $" + String.format("%.2f", currentTrip.getEstimatedBudget()));
        tvDetailTransport.setText("Transportation: " + currentTrip.getTransportation());

        if (currentTrip.getDescription() != null && !currentTrip.getDescription().isEmpty()) {
            tvDetailDescription.setText(currentTrip.getDescription());
        } else {
            tvDetailDescription.setText("No description provided");
        }

        tvDetailPacked.setText(currentTrip.isPacked() ? "Packed and Ready" : "Not packed yet");
        tvDetailAccommodation.setText(currentTrip.isHasBookedAccommodation() ?
                "Accommodation Booked" : "Accommodation not booked");
    }

    private void editTrip() {
        Intent intent = new Intent(TripDetailsActivity.this, AddEditTripActivity.class);
        intent.putExtra("TRIP_ID", tripId);
        startActivity(intent);
        finish(); // Close details and go to edit
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Trip")
                .setMessage("Are you sure you want to delete this trip to " +
                        currentTrip.getDestination() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    tripManager.deleteTrip(tripId);
                    Toast.makeText(this, "Trip deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (tripId != null) {
            loadTripDetails();
        }
    }
}

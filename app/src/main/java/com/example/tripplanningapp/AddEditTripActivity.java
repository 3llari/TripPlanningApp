package com.example.tripplanningapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddEditTripActivity extends AppCompatActivity {

    private EditText etDestination, etDescription, etBudget;
    private TextView tvStartDate, tvEndDate, tvTitle;
    private RadioGroup rgPriority, rgTransportation;
    private CheckBox cbPacked;
    private Switch switchAccommodation;
    private Button btnSave, btnCancel, btnStartDate, btnEndDate;
    private TripManager tripManager;
    private Trip currentTrip;
    private boolean isEditMode = false;
    private Calendar startCalendar, endCalendar;
    private SimpleDateFormat dateFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_trip);

        // call func to intialize views
        initializeViews();

        tripManager = new TripManager(this);
        startCalendar = Calendar.getInstance();
        endCalendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.US);

        String tripId = getIntent().getStringExtra("TRIP_ID");
        // to check if trip is new adding or editind exist one
        if (tripId != null) {
            isEditMode = true;
            tvTitle.setText("Edit Trip");
            loadTripData(tripId);
        } else {
            tvTitle.setText("Add New Trip");
        }

        setupListeners();
    }

    private void initializeViews() {
        tvTitle = findViewById(R.id.tvTitle);
        etDestination = findViewById(R.id.etDestination);
        etDescription = findViewById(R.id.etDescription);
        etBudget = findViewById(R.id.etBudget);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvEndDate = findViewById(R.id.tvEndDate);
        rgPriority = findViewById(R.id.rgPriority);
        rgTransportation = findViewById(R.id.rgTransportation);
        cbPacked = findViewById(R.id.cbPacked);
        switchAccommodation = findViewById(R.id.switchAccommodation);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
        btnStartDate = findViewById(R.id.btnStartDate);
        btnEndDate = findViewById(R.id.btnEndDate);
    }

    private void setupListeners() {
        btnStartDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        startCalendar.set(Calendar.YEAR, year);
                        startCalendar.set(Calendar.MONTH, month);
                        startCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        tvStartDate.setText(dateFormat.format(startCalendar.getTime()));
                    },
                    startCalendar.get(Calendar.YEAR),
                    startCalendar.get(Calendar.MONTH),
                    startCalendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });

        btnEndDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        endCalendar.set(Calendar.YEAR, year);
                        endCalendar.set(Calendar.MONTH, month);
                        endCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        tvEndDate.setText(dateFormat.format(endCalendar.getTime()));
                    },
                    endCalendar.get(Calendar.YEAR),
                    endCalendar.get(Calendar.MONTH),
                    endCalendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });

        btnSave.setOnClickListener(v -> saveTrip());

        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadTripData(String tripId) {
        currentTrip = tripManager.getTripById(tripId);
        if (currentTrip != null) {
            etDestination.setText(currentTrip.getDestination());
            etDescription.setText(currentTrip.getDescription());
            etBudget.setText(String.valueOf(currentTrip.getEstimatedBudget()));
            tvStartDate.setText(currentTrip.getStartDate());
            tvEndDate.setText(currentTrip.getEndDate());

            switch (currentTrip.getPriority()) {
                case "High":
                    rgPriority.check(R.id.rbHigh);
                    break;
                case "Medium":
                    rgPriority.check(R.id.rbMedium);
                    break;
                case "Low":
                    rgPriority.check(R.id.rbLow);
                    break;
            }

            switch (currentTrip.getTransportation()) {
                case "Plane":
                    rgTransportation.check(R.id.rbPlane);
                    break;
                case "Car":
                    rgTransportation.check(R.id.rbCar);
                    break;
                case "Train":
                    rgTransportation.check(R.id.rbTrain);
                    break;
                case "Bus":
                    rgTransportation.check(R.id.rbBus);
                    break;
            }

            cbPacked.setChecked(currentTrip.isPacked());
            switchAccommodation.setChecked(currentTrip.isHasBookedAccommodation());
        }
    }

    private void saveTrip() {
        String destination = etDestination.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String budgetStr = etBudget.getText().toString().trim();
        String startDate = tvStartDate.getText().toString();
        String endDate = tvEndDate.getText().toString();

        // validating the inputs
        if (destination.isEmpty()) {
            Toast.makeText(this, "Please enter destination", Toast.LENGTH_SHORT).show();
            return;
        }

        if (startDate.equals("Select Start Date")) {
            Toast.makeText(this, "Please select start date", Toast.LENGTH_SHORT).show();
            return;
        }

        if (endDate.equals("Select End Date")) {
            Toast.makeText(this, "Please select end date", Toast.LENGTH_SHORT).show();
            return;
        }

        double budget = 0.0;
        try {
            budget = Double.parseDouble(budgetStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid budget", Toast.LENGTH_SHORT).show();
            return;
        }

        int priorityId = rgPriority.getCheckedRadioButtonId();
        String priority = "Medium";
        if (priorityId != -1) {
            RadioButton rb = findViewById(priorityId);
            priority = rb.getText().toString();
        }

        int transportId = rgTransportation.getCheckedRadioButtonId();
        String transportation = "Car";
        if (transportId != -1) {
            RadioButton rb = findViewById(transportId);
            transportation = rb.getText().toString();
        }

        boolean isPacked = cbPacked.isChecked();
        boolean hasAccommodation = switchAccommodation.isChecked();

        if (isEditMode && currentTrip != null) {
            currentTrip.setDestination(destination);
            currentTrip.setDescription(description);
            currentTrip.setStartDate(startDate);
            currentTrip.setEndDate(endDate);
            currentTrip.setEstimatedBudget(budget);
            currentTrip.setPriority(priority);
            currentTrip.setTransportation(transportation);
            currentTrip.setPacked(isPacked);
            currentTrip.setHasBookedAccommodation(hasAccommodation);

            tripManager.updateTrip(currentTrip);
            Toast.makeText(this, "Trip updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Trip newTrip = new Trip(
                    null,
                    destination,
                    startDate,
                    endDate,
                    description,
                    isPacked,
                    hasAccommodation,
                    priority,
                    budget,
                    transportation
            );

            tripManager.addTrip(newTrip);
            Toast.makeText(this, "Trip added successfully", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}


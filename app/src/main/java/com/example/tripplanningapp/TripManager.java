package com.example.tripplanningapp;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TripManager {
    private static final String PREF_NAME = "TripsPref";
    private static final String KEY_TRIPS = "trips";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public TripManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // SAVE ALL TRIPS
    public void saveTrips(List<Trip> trips) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        try {
            String jsonStr = gson.toJson(trips);
            editor.putString(KEY_TRIPS, jsonStr);
            editor.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOAD ALL TRIPS
    public List<Trip> loadTrips() {
        String json = sharedPreferences.getString(KEY_TRIPS, null);

        if (json == null) {
            return new ArrayList<>();
        }

        try {
            Type tripListType = new TypeToken<ArrayList<Trip>>() {}.getType();
            List<Trip> trips = gson.fromJson(json, tripListType);
            return trips != null ? trips : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void addTrip(Trip trip) {
        List<Trip> trips = loadTrips();
        if (trip.getId() == null || trip.getId().equals("")) {
            int nextId = trips.size() + 1;
            trip.setId(String.valueOf(nextId));
        }
        trips.add(trip);
        saveTrips(trips);
    }

    // EDIT EXIST TRIP
    public void updateTrip(Trip updatedTrip) {
        List<Trip> trips = loadTrips();
        for (int i = 0; i < trips.size(); i++) {
            if (trips.get(i).getId().equals(updatedTrip.getId())) {
                trips.set(i, updatedTrip);
                break;
            }
        }
        saveTrips(trips);
    }

    public void deleteTrip(String tripId) {
        List<Trip> trips = loadTrips();
        for (int i = 0; i < trips.size(); i++) {
            if (trips.get(i).getId().equals(tripId)) {
                trips.remove(i);
                break;
            }
        }
        saveTrips(trips);
    }

    public Trip getTripById(String tripId) {
        List<Trip> trips = loadTrips();
        for (Trip trip : trips) {
            if (trip.getId().equals(tripId)) {
                return trip;
            }
        }
        return null;
    }

    public void clearAllTrips() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}

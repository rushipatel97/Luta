package com.luta.carbon.calculator.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.luta.carbon.calculator.entities.TripDetails;

import java.util.List;

@Dao
public interface TripDetailsDao {
    @Query("SELECT * FROM trip_details")
    List<TripDetails> getAll();

    @Query("SELECT * FROM trip_details where tripId = :id")
    List<TripDetails> getAll(int id);

    @Query("SELECT * FROM trip_details where tripId = :id AND timeStamp > :timeStamp LIMIT 10")
    List<TripDetails> getAll(int id, long timeStamp);

    @Query("SELECT * FROM trip_details where timeStamp < :timeStamp AND tripId = :tripId")
    List<TripDetails> getAllFinalTrips(long timeStamp, int tripId);

    @Insert
    void insert(TripDetails trip);

    @Insert
    void insertAll(List<TripDetails> trip);

    @Delete
    void delete(TripDetails trip);

    @Query("DELETE FROM trip_details where tripId = :tripId")
    void deleteAll(int tripId);
}
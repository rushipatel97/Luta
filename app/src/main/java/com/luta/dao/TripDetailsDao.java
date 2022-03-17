package com.luta.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.luta.entities.TripDetails;

import java.util.List;


@Dao
public interface TripDetailsDao {
    @Query("SELECT * FROM trip_details")
    List<TripDetails> getAll();

    @Query("SELECT * FROM trip_details where tripId = :id")
    List<TripDetails> getAll(int id);

    @Insert
    void insert(TripDetails trip);

    @Insert
    void insertAll(List<TripDetails> trip);

    @Delete
    void delete(TripDetails trip);
}
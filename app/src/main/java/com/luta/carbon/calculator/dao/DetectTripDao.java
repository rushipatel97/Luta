package com.luta.carbon.calculator.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.luta.carbon.calculator.entities.DetectTrip;

import java.util.List;

@Dao
public interface DetectTripDao {
    @Query("SELECT * FROM trip_detect")
    List<DetectTrip> getAll();

    @Query("SELECT id FROM trip_detect ORDER BY id DESC LIMIT 1")
    int getLastId();

    @Query("SELECT * FROM trip_detect ORDER BY id DESC LIMIT 1")
    DetectTrip getLastTripStatus();

    @Query("SELECT * FROM trip_detect where trip_mode = :mode ORDER BY id DESC LIMIT 1")
    DetectTrip getLastTripStatus(int mode);

    @Insert
    void insert(DetectTrip trip);

    @Update
    void update(DetectTrip trip);

    @Insert
    void insertAll(List<DetectTrip> trip);

    @Delete
    void delete(DetectTrip trip);
}
package com.luta.carbon.calculator.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.luta.carbon.calculator.entities.Trip;

import java.util.List;

@Dao
public interface TripDao {
    @Query("SELECT * FROM trip")
    List<Trip> getAll();

    @Query("SELECT id FROM trip ORDER BY id DESC LIMIT 1")
    int getLastId();

    @Insert
    void insert(Trip trip);

    @Insert
    void insertAll(List<Trip> trip);

    @Delete
    void delete(Trip trip);
}
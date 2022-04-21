package com.luta.carbon.calculator.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "trip_detect")
public class DetectTrip {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "created")
    public long created;

    @ColumnInfo(name = "trip_mode")
    public int trip_mode;

    @ColumnInfo(name = "uploaded")
    public int uploaded;

    @ColumnInfo(name = "running")
    public int running;

    @ColumnInfo(name = "tripId")
    public int tripId;
}

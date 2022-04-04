package com.luta.carbon.calculator.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "trip")
public class Trip {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "created")
    public long created;

    @ColumnInfo(name = "trip_mode")
    public String trip_mode;
}

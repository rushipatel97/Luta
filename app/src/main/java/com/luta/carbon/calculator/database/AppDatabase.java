package com.luta.carbon.calculator.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.luta.carbon.calculator.dao.DetectTripDao;
import com.luta.carbon.calculator.dao.TripDao;
import com.luta.carbon.calculator.dao.TripDetailsDao;
import com.luta.carbon.calculator.entities.DetectTrip;
import com.luta.carbon.calculator.entities.Trip;
import com.luta.carbon.calculator.entities.TripDetails;

@Database(entities = {Trip.class, TripDetails.class, DetectTrip.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TripDao tripDao();

    public abstract TripDetailsDao tripDetailsDao();

    public abstract DetectTripDao detectTripDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        // below line is to check if
        // the instance is null or not.
        if (instance == null) {
            // if the instance is null we
            // are creating a new instance
            instance =
                    // for creating a instance for our database
                    // we are creating a database builder and passing
                    // our database class with our database name.
                    Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "trip")
                            // below line is use to add fall back to
                            // destructive migration to our database.
                            .fallbackToDestructiveMigration()
                            // below line is to add callback
                            // to our database.
                            .addCallback(roomCallback)
                            // below line is to
                            // build our database.
                            .build();
        }
        // after creating an instance
        // we are returning our instance
        return instance;
    }

    private static final RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            // this method is called when database is created
        }
    };
}
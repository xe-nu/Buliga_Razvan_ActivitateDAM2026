package com.example.seminar04;


import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// clasa abstracta pt baza de date room (singleton)
@Database(entities = {Bratara.class}, version = 1, exportSchema = false)
public abstract class BratariDatabase extends RoomDatabase {

    private static final String NUME_DB = "bratari.db";
    private static volatile BratariDatabase instanta;

    public abstract BratariDao bratariDao();

    public static BratariDatabase getInstance(Context context) {
        if (instanta == null) {
            synchronized (BratariDatabase.class) {
                if (instanta == null) {
                    instanta = Room.databaseBuilder(context.getApplicationContext(), BratariDatabase.class, NUME_DB)
                            // simplificare pentru seminar: interogari pe firul principal
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return instanta;
    }
}


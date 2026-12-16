package com.example.myapplication.data.local.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.myapplication.data.local.dao.RouteSpeedDAO;
import com.example.myapplication.data.local.entity.RouteSpeed;

@Database(entities = {RouteSpeed.class}, version = 1)
public abstract class AppDataBase extends RoomDatabase {
    public abstract RouteSpeedDAO routeSpeedDAO();

    private static AppDataBase INSTANCE;

    public static AppDataBase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDataBase.class,
                    "route_speed"
            ).build();
        }
        return INSTANCE;
    }
}

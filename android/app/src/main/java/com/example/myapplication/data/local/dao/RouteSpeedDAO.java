package com.example.myapplication.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.myapplication.data.local.entity.RouteSpeed;

import java.util.List;

@Dao
public interface RouteSpeedDAO {
    @Insert
    void insertRoutSpeed(RouteSpeed routeSpeed);

    @Query("SELECT * FROM route_speed where idUser = :idUser")
    List<RouteSpeed> getAllRouteSpeedForUser(int idUser);

    @Query("DELETE FROM route_speed where id = :idRoute")
    void deleteRouteSpeed(int idRoute);
}

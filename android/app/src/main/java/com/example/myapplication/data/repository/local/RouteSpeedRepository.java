package com.example.myapplication.data.repository.local;

import android.content.Context;

import com.example.myapplication.data.callBack.DataCallBack;
import com.example.myapplication.data.local.dao.RouteSpeedDAO;
import com.example.myapplication.data.local.database.AppDataBase;
import com.example.myapplication.data.local.entity.RouteSpeed;

import java.util.List;


public class RouteSpeedRepository {

    private RouteSpeedDAO routeSpeedDAO;

    public  RouteSpeedRepository(Context context){
        AppDataBase db = AppDataBase.getInstance(context);
        routeSpeedDAO = db.routeSpeedDAO();
    }
    public void insert(RouteSpeed routeSpeed){
        new Thread(()-> routeSpeedDAO.insertRoutSpeed(routeSpeed)).start();
    }
    public void getAllRouteSpeedsForUser(int idUser, DataCallBack callback){
        new Thread(()->{
            List<RouteSpeed> list = routeSpeedDAO.getAllRouteSpeedForUser(idUser);
            callback.onResult(list);
        }).start();
    }
    public void deleteRouteSpeedForUser(int idRoute){
        new Thread(()-> routeSpeedDAO.deleteRouteSpeed(idRoute)).start();
    }



}

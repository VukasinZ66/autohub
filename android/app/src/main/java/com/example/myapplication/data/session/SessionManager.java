package com.example.myapplication.data.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "user_session";
    private static final String KEY_USERID= "userId";
    private static final String KEY_USERNAME= "userName";

    SharedPreferences prefs;
    SharedPreferences.Editor editor;
    Context context;


    public SessionManager (Context context){
        this.context = context;
        prefs = context.getSharedPreferences(PREF_NAME,Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveUser(int userId,String userName){
        editor.putInt(KEY_USERID,userId);
        editor.putString(KEY_USERNAME,userName);
        editor.apply();
    }

    public boolean isLoggedIn(){
        return prefs.contains(KEY_USERID);
    }

    public int getUserId(){
        return prefs.getInt(KEY_USERID,-1);
    }

    public String getUsername(){
        return prefs.getString(KEY_USERNAME, null);
    }

    public void logout(){
        editor.clear();
        editor.apply();
    }
}



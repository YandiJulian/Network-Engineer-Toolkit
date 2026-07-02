package com.yandiyulyan.nocassistantpro.preferences;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "NOC_SESSION";

    private static final String KEY_IS_LOGIN = "isLogin";

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public SessionManager(Context context){

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE);

        editor = preferences.edit();
    }

    public void setLogin(boolean isLogin){

        editor.putBoolean(KEY_IS_LOGIN, isLogin);
        editor.apply();

    }

    public boolean isLogin(){

        return preferences.getBoolean(
                KEY_IS_LOGIN,
                false);

    }

    public void logout(){

        editor.clear();
        editor.apply();

    }

}
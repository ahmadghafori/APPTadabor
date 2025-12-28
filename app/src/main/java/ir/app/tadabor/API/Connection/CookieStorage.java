package ir.app.tadabor.API.Connection;

import android.content.Context;
import android.content.SharedPreferences;

public class CookieStorage {
    private static final String PREFS_NAME = "Tadabor_Cookies";
    private static final String COOKIE_KEY = "session_cookie";

    public static void saveCookie(Context context, String cookie) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(COOKIE_KEY, cookie).apply();
    }

    public static String getCookie(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(COOKIE_KEY, null);
    }

    public static void clearCookie(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().remove(COOKIE_KEY).apply();
    }
}
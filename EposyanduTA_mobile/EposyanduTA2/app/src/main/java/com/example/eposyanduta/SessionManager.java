package com.example.eposyanduta;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

public class SessionManager {

    private static final String PREF_NAME = "MyAppPref";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_USER_ID = "userID";
    private static final String KEY_AUTH_TOKEN = "authToken";
    private static final String KEY_REMEMBER_TOKEN = "rememberToken";
    private static final String KEY_LOGIN_TIME = "loginTime";
    private static final String KEY_SESSION_DURATION = "sessionDuration";
    private static final String KEY_LAST_SEEN_SCHEDULE_ID = "last_seen_schedule_id";

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void setLogin(boolean isLoggedIn) {
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn);
        editor.commit();
    }

    public boolean isLoggedIn() {
        // Ambil waktu login dan durasi sesi
        long loginTime = pref.getLong(KEY_LOGIN_TIME, 2 * 60 * 1000);
        long sessionDuration = pref.getLong(KEY_SESSION_DURATION, 2 * 60 * 1000);
        long currentTime = System.currentTimeMillis();

        // Jika sesi belum habis, user tetap login
        if ((currentTime - loginTime) < sessionDuration) {
            return pref.getBoolean(KEY_IS_LOGGED_IN, false);
        } else {
            // Jika sesi habis, logout user
            clearSession();
            return false;
        }
    }

    // Simpan token dan waktu sesi
    public void createLoginSession(String authToken, long sessionDurationInMillis) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_AUTH_TOKEN, authToken);
        editor.putLong(KEY_LOGIN_TIME, System.currentTimeMillis()); // Simpan waktu login
        editor.putLong(KEY_SESSION_DURATION, sessionDurationInMillis); // Simpan durasi sesi
        editor.commit();
    }

    public void setEmail(String email) {
        editor.putString(KEY_EMAIL, email);
        editor.commit();
    }

    public int getUserId() {
        return pref.getInt(KEY_USER_ID, -1);
    }

    public void setKeyUserId(int userId) {
        editor.putInt(KEY_USER_ID, userId);
        editor.commit();
    }

    public String getEmail() {
        return pref.getString(KEY_EMAIL, "");
    }

    public void setAuthToken(String token) {
        editor.putString(KEY_AUTH_TOKEN, token);
        editor.commit();
    }

    public String getAuthToken() {
        return pref.getString(KEY_AUTH_TOKEN, "");
    }

    public void setRememberToken(String token) {
        editor.putString(KEY_REMEMBER_TOKEN, token);
        editor.commit();
    }

    // Tambahkan metode untuk mendapatkan remember_token
    public String getRememberToken() {
        return pref.getString(KEY_REMEMBER_TOKEN, "");
    }

    public void clearRememberToken() {
        editor.remove("remember_token"); // Ganti "remember_token" dengan nama kunci yang Anda gunakan
        editor.apply(); // Simpan perubahan
    }

    public boolean isRememberMeEnabled() {
        return pref.getBoolean("rememberMe", false);
    }

    public void setRememberMeEnabled(boolean enabled) {
        editor.putBoolean("rememberMe", enabled);
        editor.apply();
    }

    public int getLastSeenScheduleId() {
        return pref.getInt(KEY_LAST_SEEN_SCHEDULE_ID, 0); // default ke 0
    }
    public void setLastSeenScheduleId(int scheduleId) {
        editor.putInt(KEY_LAST_SEEN_SCHEDULE_ID, scheduleId);
        editor.apply();
    }

    public void clearSession() {
        editor.clear();
        editor.commit();
    }
}

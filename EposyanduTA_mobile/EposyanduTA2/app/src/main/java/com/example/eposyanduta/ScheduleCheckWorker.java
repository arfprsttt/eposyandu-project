package com.example.eposyanduta;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ScheduleCheckWorker extends Worker{

    public ScheduleCheckWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }
    @NonNull
    @Override
    public Result doWork() {
        String authToken = "Bearer " + getAuthToken(); // Ganti dengan metode Anda untuk mengambil token
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.getJadwal("Bearer " + authToken);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess() && apiResponse.getData() != null) {
                        // Periksa apakah ada jadwal baru dan tampilkan notifikasi
                        checkAndNotifyNewSchedule(apiResponse.getData());
                    }
                } else {
                    Log.e("ScheduleCheckWorker", "Error: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Log.e("ScheduleCheckWorker", "Failure: " + t.getMessage());
            }
        });
        return Result.success();
    }

    private String getAuthToken() {
        SessionManager sessionManager = new SessionManager(getApplicationContext());
        return sessionManager.getAuthToken();
    }

    private void checkAndNotifyNewSchedule(Object data) {
        if (data != null) {
            // Ambil data jadwal terbaru dan tampilkan notifikasi
            String title = "Jadwal Baru Tersedia!";
            String message = "Jadwal terbaru: " + data.toString(); // Ganti dengan atribut yang sesuai

            // Panggil metode untuk menampilkan notifikasi
            showNotification(title, message);
        }
    }

    private void showNotification(String title, String message) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), "YOUR_CHANNEL_ID")
                .setSmallIcon(R.drawable.baseline_circle_notifications_24) // Ganti dengan icon Anda
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(getApplicationContext());
        notificationManager.notify(1, builder.build());
    }
}

package com.example.eposyanduta;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.Manifest;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.data.Jadwal;
import com.example.eposyanduta.databinding.ActivityDataAnakBinding;
import com.example.eposyanduta.databinding.ActivityJadwalBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JadwalActivity extends AppCompatActivity{
    private ActivityJadwalBinding binding;
    private LoadingDialog loadingDialog;
    private static final int NOTIFICATION_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityJadwalBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(JadwalActivity.this);
        binding.btnBack.setOnClickListener(v -> finish());

        SessionManager sessionManager = new SessionManager(getApplicationContext());

        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            String authToken = sessionManager.getAuthToken();
            if (authToken != null && !authToken.isEmpty()) {
                fetchJadwalData(authToken);
            } else {
                Toast.makeText(JadwalActivity.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
                navigateToLogin();
            }
        }
        // Meminta izin untuk notifikasi
//        requestNotificationPermission();
        // Menjadwalkan notifikasi
//        NotificationScheduler.scheduleNotification(this);
    }

//    private void requestNotificationPermission() {
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
//            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_PERMISSION_CODE);
//        }
//    }
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
//            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                // Izin diberikan, Anda bisa langsung menampilkan notifikasi
//                Toast.makeText(this, "Izin notifikasi diberikan", Toast.LENGTH_SHORT).show();
//            } else {
//                Toast.makeText(this, "Izin notifikasi ditolak", Toast.LENGTH_SHORT).show();
//            }
//        }
//    }

    private void navigateToLogin() {
        Intent intent = new Intent(JadwalActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void fetchJadwalData(String authToken) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.getJadwal("Bearer " + authToken);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        Jadwal jadwal = new Gson().fromJson(
                                new Gson().toJson(response.body().getData()),
                                Jadwal.class
                        );

                        if (jadwal == null) {
                            Toast.makeText(JadwalActivity.this, "Belum ada jadwal, silakan tambahkan jadwal.", Toast.LENGTH_SHORT).show();
                        } else {
//                            showNotification(jadwal);
                            startRecyclerView(Collections.singletonList(jadwal));
                        }
                    } else {
                        String message = response.body().getMessage();
                        if (message == null || message.trim().isEmpty()) {
                            message = "Gagal mendapatkan data jadwal.";
                        }
                        Toast.makeText(JadwalActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(JadwalActivity.this, "Failed to fetch jadwal data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                String errorMessage = t.getMessage();
                if (errorMessage == null || errorMessage.trim().isEmpty()) {
                    errorMessage = "Terjadi kesalahan saat menghubungi server.";
                }
                Toast.makeText(JadwalActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }

//    private void showNotification(Jadwal jadwal) {
//        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
//        String channelId = "jadwal_channel";
//        String channelName = "Jadwal Notifikasi";
//
//        // Membuat channel untuk Android 8.0 (API level 26) dan yang lebih tinggi
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            NotificationChannel channel = new NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH);
//            notificationManager.createNotificationChannel(channel);
//        }
//
//        // Membuat intent untuk mengarahkan pengguna kembali ke aplikasi saat notifikasi diklik
//        Intent intent = new Intent(this, JadwalActivity.class);
//        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
//
//        // Membuat notifikasi
//        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
//                .setContentTitle(jadwal.getJudul())
//                .setContentText("Jadwal terbaru: " + jadwal.getKeterangan())
//                .setSmallIcon(R.drawable.baseline_circle_notifications_24) // Ganti dengan ikon notifikasi Anda
//                .setContentIntent(pendingIntent) // Menetapkan PendingIntent
//                .setAutoCancel(true);
//
//        // Menampilkan notifikasi
//        notificationManager.notify(1, builder.build());
//    }

    private void startRecyclerView(List<Jadwal> jadwalList) {
        JadwalListAdapter adapter = new JadwalListAdapter(JadwalActivity.this, jadwalList);
        binding.recyclerViewJadwal.setLayoutManager(new LinearLayoutManager(JadwalActivity.this));
        binding.recyclerViewJadwal.setAdapter(adapter);
    }


}
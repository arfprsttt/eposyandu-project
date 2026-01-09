package com.example.eposyanduta;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.eposyanduta.data.User;
import com.example.eposyanduta.databinding.ActivityProfileBinding;
import com.example.eposyanduta.databinding.DialogEditProfileBinding;
import com.google.gson.Gson;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {

    private ActivityProfileBinding binding;
    private LoadingDialog loadingDialog;
    private SessionManager sessionManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnLogout.setOnClickListener(v -> showAlertDialog(sessionManager));

        loadingDialog = new LoadingDialog(ProfileActivity.this);
        sessionManager = new SessionManager(getApplicationContext());

        // Cek apakah user sudah login
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
            return;
        }
        // Ambil token dari SessionManager
        String token = sessionManager.getAuthToken();
        if (token != null && !token.isEmpty()) {
            getUserData(token);
        } else {
            Toast.makeText(ProfileActivity.this, "No token found", Toast.LENGTH_SHORT).show();
            navigateToLogin();
        }

    }

    private void navigateToLogin() {
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void getUserData(String authToken) {
        loadingDialog.startLoadingDialog();
        // Ambil userID dan email dari SessionManager
        int userID = sessionManager.getUserId();
        String email = sessionManager.getEmail();

        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.getUser("Bearer " + authToken);;

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        Gson gson = new Gson();
                        User user = gson.fromJson(gson.toJson(apiResponse.getData()), User.class);

                        // Tampilkan data user di UI
                        binding.tvUsername.setText(user.getNamaUser());
                        binding.tvEmail.setText(user.getEmail());
                        binding.tvTanggalLahir.setText(formatDate(user.getTanggalLahir()));
                        binding.tvNoHp.setText(user.getNoHp());
                        binding.tvPekerjaan.setText(user.getPekerjaan());
                        binding.tvAlamat.setText(user.getAlamat());

                        binding.btnEditProfil.setOnClickListener(v -> showEditProfileDialog(user));
                    } else {
                        Toast.makeText(ProfileActivity.this, "Error: " + apiResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    handleErrorResponse(response);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(ProfileActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showEditProfileDialog(User user) {
        DialogEditProfileBinding dialogBinding = DialogEditProfileBinding.inflate(getLayoutInflater());

//        dialogBinding.getRoot().setBackgroundColor(getResources().getColor(android.R.color.white));

        // Isi data awal dari user ke dalam dialog
        dialogBinding.etNamaLengkap.setText(binding.tvUsername.getText().toString());
        dialogBinding.etTanggalLahir.setText(binding.tvTanggalLahir.getText().toString());
        dialogBinding.etNomorTelpon.setText(binding.tvNoHp.getText().toString());
        dialogBinding.etPekerjaan.setText(binding.tvPekerjaan.getText().toString());
        dialogBinding.etAlamat.setText(binding.tvAlamat.getText().toString());

        // Set tanggal lahir picker
        dialogBinding.etTanggalLahir.setOnClickListener(v -> showDatePickerDialog(dialogBinding.etTanggalLahir));

        AlertDialog.Builder builder = new AlertDialog.Builder(ProfileActivity.this);
        builder.setView(dialogBinding.getRoot());
        builder.setTitle("Edit Profile");
        builder.setPositiveButton("Save", (dialog, which) -> {
            // Ambil data dari input pengguna
            String namaUser = dialogBinding.etNamaLengkap.getText().toString();
            String tanggalLahir = dialogBinding.etTanggalLahir.getText().toString();
            String noHp = dialogBinding.etNomorTelpon.getText().toString();
            String pekerjaan = dialogBinding.etPekerjaan.getText().toString();
            String alamat = dialogBinding.etAlamat.getText().toString();

            // Validasi input
            if (isValidInput(namaUser, noHp, pekerjaan, alamat)) {
                // Lakukan update profil
                updateUserData(namaUser, tanggalLahir, noHp, pekerjaan, alamat);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private boolean isValidInput(String namaUser, String noHp, String pekerjaan, String alamat) {
        if (namaUser.isEmpty() || !namaUser.matches("[a-zA-Z\\s]+")) {
            Toast.makeText(ProfileActivity.this, "Nama hanya boleh huruf dan spasi.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (noHp.isEmpty() || !noHp.matches("\\d+")) {
            Toast.makeText(ProfileActivity.this, "Nomor telepon hanya boleh angka.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (pekerjaan.isEmpty() || !pekerjaan.matches("[a-zA-Z\\s]+")) {
            Toast.makeText(ProfileActivity.this, "Pekerjaan hanya boleh huruf dan spasi.", Toast.LENGTH_SHORT).show();
            return false;
        }
        
        if (alamat.isEmpty()) {
            Toast.makeText(ProfileActivity.this, "Alamat tidak boleh kosong.", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void showDatePickerDialog(View v) {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    calendar.set(Calendar.YEAR, selectedYear);
                    calendar.set(Calendar.MONTH, selectedMonth);
                    calendar.set(Calendar.DAY_OF_MONTH, selectedDay);

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    ((android.widget.EditText) v).setText(sdf.format(calendar.getTime()));
                },
                year, month, day
        );
        datePickerDialog.show();
    }

    private void updateUserData(String namaUser, String tanggalLahir, String noHp, String pekerjaan, String alamat) {
        loadingDialog.startLoadingDialog();
        String authToken = sessionManager.getAuthToken();

        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.updateUser("Bearer " + authToken, namaUser, tanggalLahir, noHp, pekerjaan, alamat);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        // Perbarui UI dengan data yang baru
                        binding.tvUsername.setText(namaUser);
                        binding.tvTanggalLahir.setText(tanggalLahir);
                        binding.tvNoHp.setText(noHp);
                        binding.tvPekerjaan.setText(pekerjaan);
                        binding.tvAlamat.setText(alamat);

                        Toast.makeText(ProfileActivity.this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(ProfileActivity.this, "Error: " + apiResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    handleErrorResponse(response);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(ProfileActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void handleErrorResponse(Response<ApiResponse> response) {
        try {
            if (response.errorBody() != null) {
                String errorResponse = response.errorBody().string();
                Log.e("ErrorResponse", errorResponse);
                Toast.makeText(ProfileActivity.this, "Server Error: " + errorResponse, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(ProfileActivity.this, "Unknown error occurred", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(ProfileActivity.this, "Error parsing error response.", Toast.LENGTH_SHORT).show();
        }
    }

    private String formatDate(String apiDate) {
        SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat newFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            Date date = originalFormat.parse(apiDate);
            if (date != null) {
                return newFormat.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "";
    }

    private void showAlertDialog(SessionManager sessionManager) {
        AlertDialog.Builder builder = new AlertDialog.Builder(ProfileActivity.this);
        builder.setTitle("Logout");
        builder.setMessage("Are you sure you want to logout?");

        builder.setPositiveButton("Yes", (dialog, which) -> {
            dialog.dismiss();
            sessionManager.clearSession();
            Toast.makeText(ProfileActivity.this, "Logout Success", Toast.LENGTH_SHORT).show();
            navigateToLogin();
        });

        builder.setNegativeButton("No", (dialog, which) -> dialog.dismiss());
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
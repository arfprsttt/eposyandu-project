package com.example.eposyanduta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.ActivityDataAnakBinding;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DataAnak extends AppCompatActivity implements BottomSheetAnakForm.OnItemClickListener, ChildrenListAdapter.OnItemClickListener{
    private ActivityDataAnakBinding binding;
    private  BottomSheetAnakForm bottomSheetFragment;
    private LoadingDialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataAnakBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(DataAnak.this);
        binding.btnBack.setOnClickListener(v -> finish());

        SessionManager sessionManager = new SessionManager(getApplicationContext());

        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            initView();
            String authToken = sessionManager.getAuthToken();
            if (authToken != null && !authToken.isEmpty()) {
                fetchChildrenData(authToken);
            } else {
                Toast.makeText(DataAnak.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
                navigateToLogin();
            }
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(DataAnak.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onItemClicked(ChildData childData, View view) {
        insertChildData(childData.getNamaAnak(), childData.getTempatLahir(), childData.getTanggalLahir(), childData.getJenisKelamin());
    }

//    private void initializeUserId(String email, SessionManager sessionManager) {
//        loadingDialog.startLoadingDialog();
//
//        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
//        Call<ApiResponse> call = apiInterface.fetchUserIdByEmail(email);
//        call.enqueue(new Callback<ApiResponse>() {
//            @Override
//            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
//                loadingDialog.dismissDialog();
//                if (response.isSuccessful() && response.body() != null) {
//                    if (response.body().isSuccess() && response.body().getData() != null) {
//                        try {
//                            int userId = Integer.parseInt(response.body().getData().toString());
//                            sessionManager.setKeyUserId(userId);
//                        } catch (NumberFormatException e) {
//                            e.printStackTrace();
//                            Toast.makeText(DataAnak.this, "Invalid user ID format", Toast.LENGTH_SHORT).show();
//                        }
//                    } else {
//                        Toast.makeText(DataAnak.this, "Error: " + response.body().getData().toString(), Toast.LENGTH_SHORT).show();
//                    }
//                } else {
//                    Toast.makeText(DataAnak.this, "Failed to fetch user ID", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ApiResponse> call, Throwable t) {
//                loadingDialog.dismissDialog();
//                Toast.makeText(DataAnak.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }

    private void insertChildData(String namaAnak, String tempatLahir, String tanggalLahir, String jenisKelamin) {
        loadingDialog.startLoadingDialog();

        String authToken = new SessionManager(getApplicationContext()).getAuthToken();
        if (authToken == null || authToken.isEmpty()) {
            loadingDialog.dismissDialog();
            Toast.makeText(DataAnak.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
            navigateToLogin();
            return;
        }

        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.insertChild("Bearer " + authToken, namaAnak, tempatLahir, tanggalLahir, jenisKelamin);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        if (bottomSheetFragment != null) {
                            bottomSheetFragment.closeBottomSheet();
                        }
                        Toast.makeText(DataAnak.this, "Data anak berhasil ditambahkan", Toast.LENGTH_SHORT).show();
                        fetchChildrenData(authToken);
                    } else {
                        Toast.makeText(DataAnak.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    try {
                        String errorBody = response.errorBody().string();
                        Toast.makeText(DataAnak.this, "Gagal menambahkan data anak: " + errorBody, Toast.LENGTH_SHORT).show();
                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(DataAnak.this, "Gagal menambahkan data anak", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(DataAnak.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchChildrenData(String authToken) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.fetchChildrenByUser("Bearer " + authToken);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        List<ChildData> childrens = new Gson().fromJson(
                                new Gson().toJson(response.body().getData()),
                                new TypeToken<List<ChildData>>() {}.getType()
                        );

                        // Log data received
                        Log.d("FetchChildren", "Data received: " + childrens.toString());

                        if (childrens == null || childrens.isEmpty()) {
                            // Jika tidak ada data anak, tampilkan notifikasi di layar
                            binding.recyclerViewAnak.setVisibility(View.GONE);  // Sembunyikan RecyclerView
                            binding.emptyDataText.setVisibility(View.VISIBLE); // Tampilkan TextView
                        } else {
                            binding.recyclerViewAnak.setVisibility(View.VISIBLE); // Tampilkan RecyclerView
                            binding.emptyDataText.setVisibility(View.GONE); // Sembunyikan TextView
                            startRecylerView(childrens); // Inisialisasi RecyclerView dengan data anak
                        }
                    } else {
                        Toast.makeText(DataAnak.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(DataAnak.this, "Data Anak Belum Ada", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(DataAnak.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startRecylerView(List<ChildData> childData) {
        ChildrenListAdapter adapter = new ChildrenListAdapter(DataAnak.this, childData);
        adapter.setOnItemClickListener(this);  // Set listener di sini
        binding.recyclerViewAnak.setLayoutManager(new LinearLayoutManager(DataAnak.this));
        binding.recyclerViewAnak.setAdapter(adapter);
    }

    private void initView() {
        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnTambah.setOnClickListener(view -> {
            bottomSheetFragment = new BottomSheetAnakForm();
            bottomSheetFragment.setOnItemClickListener(DataAnak.this);
            bottomSheetFragment.show(getSupportFragmentManager(), bottomSheetFragment.getTag());
        });
    }

    @Override
    public void onItemClick(ChildData childData, View view) {
        Intent intent = new Intent(DataAnak.this, ActivityAnakDetail.class);
        intent.putExtra("childData", childData);
        startActivity(intent);
    }
}
package com.example.eposyanduta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.eposyanduta.data.CatatanMotorik;
import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.ActivityCatatanDetailBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CatatanDetailActivity extends AppCompatActivity implements CatatanListAdapter.OnItemClickListener{

    private ActivityCatatanDetailBinding binding;
    private LoadingDialog loadingDialog;
    private ChildData selectedChild;
    private String authToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCatatanDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(this);

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        authToken = sessionManager.getAuthToken();

        // Ambil data anak yang dipilih dari Intent
        selectedChild = (ChildData) getIntent().getSerializableExtra("childData");

        // Pastikan selectedChild tidak null
        if (selectedChild != null) {
            fetchCatatan(selectedChild.getId(), authToken);
        } else {
            Toast.makeText(this, "Data anak tidak ditemukan.", Toast.LENGTH_SHORT).show();
            finish(); // Tutup activity jika tidak ada data anak
        }

        initView();
        binding.fabAddCatatan.setOnClickListener(v -> showAddCatatanBottomSheet(null));
    }

    private void showAddCatatanBottomSheet(CatatanMotorik catatanMotorik) {
        BottomSheetAddCatatan bottomSheet = BottomSheetAddCatatan.newInstance(selectedChild, catatanMotorik);
        bottomSheet.setOnCatatanAddedListener(() -> fetchCatatan(selectedChild.getId(), authToken));
        bottomSheet.show(getSupportFragmentManager(), bottomSheet.getTag());
    }



    private void initView() {
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void fetchCatatan(int anakId, String authToken) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.getCatatanByAnak(anakId, "Bearer " + authToken);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        // Parsing data catatan
                        List<CatatanMotorik> catatanList = new Gson().fromJson(
                                new Gson().toJson(response.body().getData()),
                                new TypeToken<List<CatatanMotorik>>() {}.getType()
                        );

                        // Mengatur nama anak untuk setiap catatan
                        for (CatatanMotorik catatan : catatanList) {
                            catatan.setNamaAnak(selectedChild.getNamaAnak());
                        }
                        startRecyclerView(catatanList);
                    } else {
                        Toast.makeText(CatatanDetailActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(CatatanDetailActivity.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(CatatanDetailActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void startRecyclerView(List<CatatanMotorik> catatanList) {
        CatatanListAdapter adapter = new CatatanListAdapter(catatanList, this);
        binding.recyclerViewCatatan.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewCatatan.setAdapter(adapter);
        adapter.setOnItemClickListener(this);
    }

    @Override
    public void onItemClick(CatatanMotorik catatanMotorik, View view) {
        Intent intent = new Intent(this, ActivityAnakDetail.class);
        intent.putExtra("catatanMotorik", catatanMotorik); // Pass the CatatanMotorik if needed
        startActivity(intent);
    }

    @Override
    public void onEditClick(CatatanMotorik catatanMotorik) {
        if (catatanMotorik != null) {
            showAddCatatanBottomSheet(catatanMotorik);
        } else {
            Toast.makeText(this, "Catatan tidak ditemukan untuk diperbarui.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDeleteClick(CatatanMotorik catatanMotorik) {
        if (catatanMotorik != null) {
            new AlertDialog.Builder(this)
                    .setTitle("Konfirmasi Hapus")
                    .setMessage("Apakah Anda yakin ingin menghapus catatan ini?")
                    .setPositiveButton("Hapus", (dialog, which) -> deleteCatatan(catatanMotorik))
                    .setNegativeButton("Batal", null)
                    .show();
        } else {
            Toast.makeText(this, "Catatan tidak ditemukan untuk dihapus.", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteCatatan(CatatanMotorik catatanMotorik) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.deleteCatatan(catatanMotorik.getId(), "Bearer " + authToken);

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(CatatanDetailActivity.this, "Catatan berhasil dihapus.", Toast.LENGTH_SHORT).show();
                    fetchCatatan(selectedChild.getId(), authToken); // Refresh daftar catatan
                } else {
                    Toast.makeText(CatatanDetailActivity.this, "Gagal menghapus catatan.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(CatatanDetailActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


}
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
import com.example.eposyanduta.databinding.ActivityPerkembanganBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerkembanganActivity extends AppCompatActivity implements ChildrenListAdapter.OnItemClickListener{
    private ActivityPerkembanganBinding binding;
    private LoadingDialog loadingDialog;
    private String authToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPerkembanganBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(PerkembanganActivity.this);

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            authToken = sessionManager.getAuthToken();
            initData();
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(PerkembanganActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void initData() {
        fetchChildrenData(authToken);
        initView();
    }

    private void initView() {
        binding.btnBack.setOnClickListener(v -> finish());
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

                        // Pastikan children list tidak kosong sebelum menyetel adapter
                        if (childrens != null && !childrens.isEmpty()) {
                            startRecyclerView(childrens);
                        } else {
                            Toast.makeText(PerkembanganActivity.this, "Belum ada data anak, masukan data anak.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(PerkembanganActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(PerkembanganActivity.this, "Belum ada data anak, masukan data anak.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(PerkembanganActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startRecyclerView(List<ChildData> childData) {
        ChildrenListAdapter adapter = new ChildrenListAdapter(PerkembanganActivity.this, childData);

        binding.recyclerViewAnak.setLayoutManager(new LinearLayoutManager(PerkembanganActivity.this));
        binding.recyclerViewAnak.setAdapter(adapter);
        adapter.setOnItemClickListener(this);
    }


    @Override
    public void onItemClick(ChildData childData, View view) {
        Intent intent = new Intent(PerkembanganActivity.this, PerkembanganDetailActivity.class);
        intent.putExtra("childData", childData);
        startActivity(intent);
    }
}
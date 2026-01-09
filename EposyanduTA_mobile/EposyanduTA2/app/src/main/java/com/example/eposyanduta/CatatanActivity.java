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
import com.example.eposyanduta.databinding.ActivityCatatanBinding;
import com.example.eposyanduta.databinding.ActivityDataAnakBinding;
import com.example.eposyanduta.databinding.ActivityPerkembanganBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CatatanActivity extends AppCompatActivity implements ChildrenListAdapter.OnItemClickListener{
    private ActivityCatatanBinding binding;
    private LoadingDialog loadingDialog;
    private String authToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCatatanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(CatatanActivity.this);

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            authToken = sessionManager.getAuthToken();
            initData();
        }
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
                        // Parsing data anak
                        List<ChildData> childrens = new Gson().fromJson(
                                new Gson().toJson(response.body().getData()),
                                new TypeToken<List<ChildData>>() {}.getType()
                        );
                        if (childrens != null && !childrens.isEmpty()) {
                            startRecyclerView(childrens);
                        } else {
                            Toast.makeText(CatatanActivity.this, "Belum ada data anak, masukan data anak.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(CatatanActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(CatatanActivity.this, "Belum ada data anak, masukan data anak.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Log.e("FetchChildren", "Error: " + t.getMessage());
                Toast.makeText(CatatanActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void startRecyclerView(List<ChildData> childData) {
        ChildrenListAdapter adapter = new ChildrenListAdapter(CatatanActivity.this, childData);

        binding.recyclerViewAnak.setLayoutManager(new LinearLayoutManager(CatatanActivity.this));
        binding.recyclerViewAnak.setAdapter(adapter);
        adapter.setOnItemClickListener(this);
    }

    private void navigateToLogin() {
        Intent intent = new Intent(CatatanActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onItemClick(ChildData childData, View view) {
        Intent intent = new Intent(CatatanActivity.this, CatatanDetailActivity.class);
        intent.putExtra("childData", childData);
        startActivity(intent);
    }

}
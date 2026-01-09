package com.example.eposyanduta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.databinding.ActivityMainBinding;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements HorizontalArticleAdapter.OnItemClickListener{

    private ActivityMainBinding binding;
    private LoadingDialog loadingDialog;
    private List<Article> allArticles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(MainActivity.this);
        SessionManager sessionManager = new SessionManager(getApplicationContext());

        // Cek apakah user sudah login
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            String email = sessionManager.getEmail();
            int userId = sessionManager.getUserId();
            if (userId == -1) {
                initializeUserId(email, sessionManager);
            }
            initView();

            // Fetch articles setelah login dan inisialisasi view
            String authToken = sessionManager.getAuthToken();
            if (authToken != null && !authToken.isEmpty()) {
                fetchArticles(authToken);
            } else {
                Toast.makeText(MainActivity.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
                navigateToLogin();
            }
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void initView() {
        binding.menuperkembangan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PerkembanganActivity.class);
                startActivity(intent);
            }
        });
        binding.menuanak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DataAnak.class);
                startActivity(intent);
            }
        });

        binding.menubmi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, BMIActivity.class);
                startActivity(intent);
            }
        });

        binding.menujadwal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, JadwalActivity.class);
                startActivity(intent);
            }
        });

        binding.navDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        binding.navArtikel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ArticleActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        binding.navCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CatatanActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        binding.tvLebihbanyak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ArticleActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        binding.navAkun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle Notifications button click
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });
    }

    private void initializeUserId(String email, SessionManager sessionManager) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.fetchUserIdByEmail(email);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess() && response.body().getData() != null) {
                        try {
                            int userId = Integer.parseInt(response.body().getData().toString());
                            sessionManager.setKeyUserId(userId);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            Toast.makeText(MainActivity.this, "Invalid user ID format", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(MainActivity.this, "Error: " + response.body().getData().toString(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Failed to fetch user ID", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onItemClick(Article artikel) {
        Intent intent = new Intent(MainActivity.this, ArticleDetailActivity.class);
        intent.putExtra("ARTICLE_ID", artikel.getId()); // Pastikan ID dikirim dengan benar
        startActivity(intent);
    }

    private void fetchArticles(String authToken) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<List<Article>> call = apiInterface.getAllArticles("Bearer " + authToken);
        call.enqueue(new Callback<List<Article>>() {
            @Override
            public void onResponse(Call<List<Article>> call, Response<List<Article>> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    allArticles = response.body();
                    startRecyclerView(allArticles); // Show all articles by default
                } else {
                    Toast.makeText(MainActivity.this, "Failed to fetch artikel data", Toast.LENGTH_SHORT).show();
                    Log.e("API_ERROR", "Response not successful. Response code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Article>> call, Throwable t) {
                loadingDialog.dismissDialog();
                String errorMessage = t.getMessage();
                if (errorMessage == null || errorMessage.trim().isEmpty()) {
                    errorMessage = "Terjadi kesalahan saat menghubungi server.";
                }
                Toast.makeText(MainActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", "Error occurred during API call", t);
            }
        });
    }

    private void startRecyclerView(List<Article> artikelList) {
        RecyclerView recyclerView = binding.rvArtikelMenu;
        HorizontalArticleAdapter adapter = new HorizontalArticleAdapter(this, artikelList);
        // Set up item click listener on the adapter
        adapter.setOnItemClickListener(artikel -> {
            Intent intent = new Intent(MainActivity.this, ArticleDetailActivity.class);
            intent.putExtra("ARTICLE_ID", artikel.getId()); // Pastikan ID dikirim dengan benar
            startActivity(intent);
        });
        // Set LayoutManager to LinearLayoutManager with horizontal orientation
        LinearLayoutManager horizontalLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(horizontalLayoutManager);
        recyclerView.setAdapter(adapter);
    }
}
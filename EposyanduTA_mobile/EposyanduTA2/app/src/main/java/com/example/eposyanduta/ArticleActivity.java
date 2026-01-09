package com.example.eposyanduta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.data.Kategori;
import com.example.eposyanduta.databinding.ActivityArticleBinding;
import com.example.eposyanduta.databinding.ActivityJadwalBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ArticleActivity extends AppCompatActivity {
    private ActivityArticleBinding binding;
    private LoadingDialog loadingDialog;
    private List<Article> allArticles;
    private Button activeButton;
    private ArticleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityArticleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(ArticleActivity.this);
        binding.btnBack.setOnClickListener(v -> finish());

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            String authToken = sessionManager.getAuthToken();
            if (authToken != null && !authToken.isEmpty()) {
                fetchAllArticles(authToken); // Fetch all articles by default
                fetchCategories(authToken);
            } else {
                Toast.makeText(ArticleActivity.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
                navigateToLogin();
            }
        }
    }

    private void fetchCategories(String authToken) {
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<List<Kategori>> call = apiInterface.getCategories("Bearer " + authToken);
        call.enqueue(new Callback<List<Kategori>>() {
            @Override
            public void onResponse(Call<List<Kategori>> call, Response<List<Kategori>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Kategori> kategoriList = response.body();
                    setupKategoriRecyclerView(kategoriList); // Set RecyclerView kategori
                } else {
                    Toast.makeText(ArticleActivity.this, "Failed to load categories", Toast.LENGTH_SHORT).show();
                    Log.e("API_ERROR", "Response not successful. Response code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Kategori>> call, Throwable t) {
                Toast.makeText(ArticleActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", "Error occurred during API call", t);
            }
        });
    }

    private void setupKategoriRecyclerView(List<Kategori> kategoriList) {
        KategoriAdapter adapter = new KategoriAdapter(kategoriList, kategori -> {
            // Tangani klik kategori
            if (kategori.getId() == -1) {
                // ID -1 untuk tombol "Semua"
                startRecyclerView(allArticles);
            } else {
                fetchArticlesByCategory(new SessionManager(getApplicationContext()).getAuthToken(), kategori.getId());
            }
        });

        // Inisialisasi RecyclerView kategori
        RecyclerView categoryRecyclerView = binding.recyclerCategory;
        categoryRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        categoryRecyclerView.setAdapter(adapter);

        // Tambahkan kategori "Semua" di awal
        kategoriList.add(0, new Kategori(-1, "Semua"));
        adapter.notifyItemInserted(0);
    }

//    private void createCategoryButtons(List<Kategori> kategoriList) {
//        LinearLayout categoryContainer = binding.recyclerCategory;
//        categoryContainer.removeAllViews(); // Clear previous buttons
//
//        // Define button "Semua"
//        Button buttonSemua = new Button(this);
//        buttonSemua.setText("Semua");
//        buttonSemua.setLayoutParams(new LinearLayout.LayoutParams(
//                LinearLayout.LayoutParams.WRAP_CONTENT,
//                LinearLayout.LayoutParams.WRAP_CONTENT
//        ));
//        // Set background and text color for "Semua" button
//        buttonSemua.setBackgroundResource(R.drawable.btn_article_cat_selected); // Style for selected button
//        buttonSemua.setTextColor(getResources().getColor(android.R.color.white));
//
//        buttonSemua.setOnClickListener(v -> {
//            setActiveButton(buttonSemua); // Update the active button appearance
//            startRecyclerView(allArticles); // Display all articles
//        });
//        categoryContainer.addView(buttonSemua);
//
//        // Set the active button initially to "Semua"
//        Button activeButton = buttonSemua;
//
//        // Tambahkan tombol-tombol kategori lainnya
//        for (Kategori kategori : kategoriList) {
//            Button button = new Button(this);
//            button.setText(kategori.getNama());
//            button.setLayoutParams(new LinearLayout.LayoutParams(
//                    LinearLayout.LayoutParams.WRAP_CONTENT,
//                    LinearLayout.LayoutParams.WRAP_CONTENT
//            ));
//
//            // Set the background for unselected buttons
//            button.setBackgroundResource(R.drawable.btn_article_cat_unselected);
//            button.setTextColor(getResources().getColor(android.R.color.black)); // Default color for unselected buttons
//
//            // Set OnClickListener for category button
//            button.setOnClickListener(v -> {
//                if (activeButton != null && activeButton == buttonSemua) {
//                    // Change the appearance of the "Semua" button to unselected
//                    buttonSemua.setBackgroundResource(R.drawable.btn_article_cat_unselected);
//                    buttonSemua.setTextColor(getResources().getColor(android.R.color.black));
//                }
//                setActiveButton(button); // Update the active button appearance
//                fetchArticlesByCategory(new SessionManager(getApplicationContext()).getAuthToken(), kategori.getId()); // Fetch articles by category
//            });
//
//            // Add the button to the container
//            categoryContainer.addView(button);
//        }
//    }

    private void setActiveButton(Button selectedButton) {
        // Reset the previous active button appearance, if any
        if (activeButton != null) {
            activeButton.setBackgroundResource(R.drawable.btn_article_cat_unselected);
            activeButton.setTextColor(getResources().getColor(android.R.color.black));
        }

        // Update the new active button appearance
        selectedButton.setBackgroundResource(R.drawable.btn_article_cat_selected);
        selectedButton.setTextColor(getResources().getColor(android.R.color.white));

        // Set the new active button
        activeButton = selectedButton;
    }

    private void fetchArticlesByCategory(String authToken, int kategoriId){
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<List<Article>> call = apiInterface.getArticlesByCategory(kategoriId, "Bearer " + authToken);
        // Tambahkan log untuk melihat URL yang dibentuk oleh Retrofit
        Log.d("fetchArticlesByCategory", "Request URL: " + call.request().url());
        call.enqueue(new Callback<List<Article>>() {
            @Override
            public void onResponse(Call<List<Article>> call, Response<List<Article>> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    List<Article> filteredArticles = response.body();
                    Log.d("fetchArticlesByCategory", "Fetched " + filteredArticles.size() + " articles for category ID: " + kategoriId);
                    startRecyclerView(filteredArticles); // Show articles by selected category
                } else {
                    Log.e("fetchArticlesByCategory", "Failed to fetch articles for category ID: " + kategoriId);
                    Log.e("fetchArticlesByCategory", "Response code: " + response.code());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("fetchArticlesByCategory", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            Log.e("fetchArticlesByCategory", "Error reading error body", e);
                        }
                    }
                    Toast.makeText(ArticleActivity.this, "Belum Ada Artikel", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Article>> call, Throwable t) {
                loadingDialog.dismissDialog();
                String errorMessage = t.getMessage();
                if (errorMessage == null || errorMessage.trim().isEmpty()) {
                    errorMessage = "Terjadi kesalahan saat menghubungi server.";
                }
                Toast.makeText(ArticleActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                Log.e("fetchArticlesByCategory", "Error occurred during API call", t);
            }
        });
    }

    private void startRecyclerView(List<Article> artikelList) {
        if (adapter == null) {
            // Inisialisasi RecyclerView dan Adapter untuk pertama kalinya
            RecyclerView recyclerView = binding.articleRV;
            adapter = new ArticleAdapter(this, artikelList);
            adapter.setOnItemClickListener(artikel -> {
                Intent intent = new Intent(ArticleActivity.this, ArticleDetailActivity.class);
                intent.putExtra("ARTICLE_ID", artikel.getId());
                startActivity(intent);
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);
        } else {
            // Jika adapter sudah ada, cukup perbarui data set-nya
            adapter.updateArticles(artikelList);
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(ArticleActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void fetchAllArticles(String authToken) {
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
                    Toast.makeText(ArticleActivity.this, "Failed to fetch artikel data", Toast.LENGTH_SHORT).show();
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
                Toast.makeText(ArticleActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", "Error occurred during API call", t);
            }
        });
    }



}


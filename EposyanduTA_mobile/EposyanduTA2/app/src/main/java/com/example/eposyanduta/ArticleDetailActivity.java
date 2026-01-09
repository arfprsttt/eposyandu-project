package com.example.eposyanduta;

import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.eposyanduta.data.Article;
import com.example.eposyanduta.databinding.ActivityArticleDetailBinding;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ArticleDetailActivity extends AppCompatActivity {
    private ActivityArticleDetailBinding binding;
    private LoadingDialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityArticleDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(ArticleDetailActivity.this);
        binding.backBtn.setOnClickListener(v -> finish());
        int artikelId = getIntent().getIntExtra("ARTICLE_ID", -1);
        if (artikelId == -1) {
            Toast.makeText(this, "Invalid article ID.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        String authToken = sessionManager.getAuthToken();
        if (authToken != null && !authToken.isEmpty()) {
            fetchArtickelDetails(authToken, artikelId);
        } else {
            Toast.makeText(ArticleDetailActivity.this, "Token tidak valid, silakan login ulang.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void fetchArtickelDetails(String authToken, int artikelId){
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<Article> call = apiInterface.getArticleDetails("Bearer " + authToken, artikelId);
        call.enqueue(new Callback<Article>() {
            @Override
            public void onResponse(Call<Article> call, Response<Article> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    Article artikel = response.body();
                    // Populate UI with article details
                    binding.tvJudulBerita.setText(artikel.getJudulArtikel());
                    binding.tvAuthorBerita.setText(artikel.getPenulis());
                    binding.tvTimeBerita.setText(artikel.getTanggalArtikel());
                    // Menampilkan deskripsi tanpa tag HTML
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                        binding.tvDeskripsiBerita.setText(Html.fromHtml(artikel.getDeskripsi(), Html.FROM_HTML_MODE_LEGACY));
                    } else {
                        binding.tvDeskripsiBerita.setText(Html.fromHtml(artikel.getDeskripsi()));
                    }

                    // Load image
                    String imageUrl = "https://posyandupujiwidodo.my.id/images/" + artikel.getImageUrl();
                    Glide.with(ArticleDetailActivity.this)
                            .load(imageUrl)
                            .placeholder(R.drawable.baseline_image_search_24)
                            .error(R.drawable.baseline_broken_image_24)
                            .into(binding.ivNewsImage);


                } else {
                    // Log error for debugging
                    Log.e("API_ERROR", "Failed to fetch article details. Response code: " + response.code());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("API_ERROR", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    Toast.makeText(ArticleDetailActivity.this, "Failed to fetch article details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Article> call, Throwable t) {
                loadingDialog.dismissDialog();
                String errorMessage = t.getMessage();
                if (errorMessage == null || errorMessage.trim().isEmpty()) {
                    errorMessage = "Terjadi kesalahan saat menghubungi server.";
                }
                // Log the error for debugging
                Log.e("API_ERROR", "Error occurred during API call", t);
                Toast.makeText(ArticleDetailActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
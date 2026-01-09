package com.example.eposyanduta;

import android.content.DialogInterface;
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

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.data.DevelopmentData;
import com.example.eposyanduta.databinding.ActivityPerkembanganDetailBinding;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.graphics.Color;


public class PerkembanganDetailActivity extends AppCompatActivity implements PerkembanganListAdapter.OnItemClickListener{
    private LoadingDialog loadingDialog;
    private ActivityPerkembanganDetailBinding binding;
    private ChildData childDataSaved;
    private String authToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPerkembanganDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(PerkembanganDetailActivity.this);

        SessionManager sessionManager = new SessionManager(getApplicationContext());
        if (!sessionManager.isLoggedIn()) {
            navigateToLogin();
        } else {
            authToken = sessionManager.getAuthToken();
        }

        Intent intent = getIntent();
        if (intent.hasExtra("childData")) {
            ChildData childData = (ChildData) intent.getSerializableExtra("childData");
            if (childData != null) {
                childDataSaved = childData;
                initView(childData);
                fetchDevelopmentByChild(childData.getId());
            } else {
                Toast.makeText(this, "Child data is null", Toast.LENGTH_SHORT).show();
                finish(); // Close activity to avoid further null reference issues
            }
        } else {
            Toast.makeText(this, "No child data in intent", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(PerkembanganDetailActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void fetchDevelopmentByChild(int anakId) {
        if (authToken == null || authToken.isEmpty()) {
            Toast.makeText(this, "Auth token is missing", Toast.LENGTH_SHORT).show();
            return;
        }
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.fetchDevelopmentByChild("Bearer " + authToken, anakId);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        // Ambil child dan developments dari data respons
                        Map<String, Object> data = (Map<String, Object>) response.body().getData();
                        Log.d("API Response", new Gson().toJson(data.get("child")));

                        // Parsing objek child
                        ChildData childData = new Gson().fromJson(
                                new Gson().toJson(data.get("child")),
                                ChildData.class
                        );

                        // Parsing list developments
                        List<DevelopmentData> developments = new Gson().fromJson(
                                new Gson().toJson(data.get("developments")),
                                new TypeToken<List<DevelopmentData>>() {}.getType()
                        );
                        Log.d("Parsed ChildData", "Nama Anak: " + childData.getNamaAnak());

                        // Gunakan child dan developments sesuai kebutuhan
                        initView(childData);
                        startRecylerView(developments);
                        setupLineChartDevData(developments);
                    } else {
                        Toast.makeText(PerkembanganDetailActivity.this, "Error: " + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(PerkembanganDetailActivity.this, "Data Perkembangan Belum Ada", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Toast.makeText(PerkembanganDetailActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupLineChartDevData(List<DevelopmentData> developmentData) {
        List<Entry> weightValues = new ArrayList<>();
        List<Entry> heightValues = new ArrayList<>();
        List<Entry> headCircumferenceValues = new ArrayList<>();
        List<String> dates = extractDevelopmentDates(developmentData);
        Float i = 0f;

        // Adding data to each list
        for (DevelopmentData develop : developmentData) {
            weightValues.add(new Entry(i, develop.getBeratPerkembangan()));
            heightValues.add(new Entry(i, develop.getTinggiPerkembangan()));
            headCircumferenceValues.add(new Entry(i, develop.getKepalaPerkembangan()));
            i += 1;
        }

        String[] dateArray = dates.toArray(new String[0]);
        AxisDateFormatter dateFormatter = new AxisDateFormatter(dateArray);

        // Setting up X-axis with date formatter
        XAxis xAxis = binding.perkembanganGraph.getXAxis();
        xAxis.setLabelCount(weightValues.size());
        xAxis.setGranularity(1.0f);
        xAxis.setValueFormatter(dateFormatter);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);

        // Creating LineDataSet for weight (Berat Badan)
        LineDataSet weightDataSet = new LineDataSet(weightValues, "Berat Badan (kg)");
        weightDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        weightDataSet.setColor(Color.CYAN); // Set color
        weightDataSet.setCircleRadius(5.0f);
        weightDataSet.setCircleColor(Color.CYAN);
        weightDataSet.setLineWidth(2f);
        weightDataSet.setValueTextSize(10f);

        // Creating LineDataSet for height (Tinggi Badan)
        LineDataSet heightDataSet = new LineDataSet(heightValues, "Tinggi Badan (cm)");
        heightDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        heightDataSet.setColor(Color.MAGENTA); // Set color
        heightDataSet.setCircleRadius(5.0f);
        heightDataSet.setCircleColor(Color.MAGENTA);
        heightDataSet.setLineWidth(2f);
        heightDataSet.setValueTextSize(10f);

        // Creating LineDataSet for head circumference (Lingkar Kepala)
        LineDataSet headCircumferenceDataSet = new LineDataSet(headCircumferenceValues, "Lingkar Kepala (cm)");
        headCircumferenceDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        headCircumferenceDataSet.setColor(Color.parseColor("#FFA500")); // Set color
        headCircumferenceDataSet.setCircleRadius(5.0f);
        headCircumferenceDataSet.setCircleColor(Color.parseColor("#FFA500"));
        headCircumferenceDataSet.setLineWidth(2f);
        headCircumferenceDataSet.setValueTextSize(10f);

        // Combining all datasets into a single LineData object
        LineData lineData = new LineData(weightDataSet, heightDataSet, headCircumferenceDataSet);

        // Configuring legend for the chart
        Legend legend = binding.perkembanganGraph.getLegend();
        legend.setEnabled(true);
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);

        // Disabling description
        binding.perkembanganGraph.getDescription().setEnabled(false);

        // Setting the data and refreshing the chart
        binding.perkembanganGraph.setData(lineData);
        binding.perkembanganGraph.animateXY(1000, 1000, Easing.EaseInOutCubic);
        binding.perkembanganGraph.invalidate();
    }

    private List<String> extractDevelopmentDates(List<DevelopmentData> developmentDataList) {
        List<String> dates = new ArrayList<>();
        for (DevelopmentData data : developmentDataList) {
            dates.add(data.getTglPerkembangan());
        }
        return dates;
    }

    private void startRecylerView(List<DevelopmentData> developments) {
        PerkembanganListAdapter adapter = new PerkembanganListAdapter(PerkembanganDetailActivity.this, developments);
        binding.rvPerkembangan.setLayoutManager(new LinearLayoutManager(PerkembanganDetailActivity.this));
        binding.rvPerkembangan.setAdapter(adapter);
        adapter.setOnItemClickListener(this);
    }

    private void initView(ChildData childData) {
        binding.btnBack.setOnClickListener(v -> finish());
        if (childData.getNamaAnak() != null) {
            binding.tvAnak.setText(childData.getNamaAnak());
        } else {
            binding.tvAnak.setText("Unknown");
        }

        SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat targetFormat = new SimpleDateFormat("dd MMMM yyyy"); // Format target dengan locale Indonesia

        try {
            if (childData.getTanggalLahir() != null) {
                Date date = originalFormat.parse(childData.getTanggalLahir());
                String formattedDate = targetFormat.format(date);
                binding.tvTanggalLahir.setText(formattedDate);
            } else {
                binding.tvTanggalLahir.setText("Unknown Date");
            }
        } catch (ParseException e) {
            e.printStackTrace();
            binding.tvTanggalLahir.setText("Invalid Date");
        }

        // Menampilkan status stunting
        if (childData.getStatusStunting() != null) {
            binding.riwayatStunting.setText("Anak Anda: " + childData.getStatusStunting());
        } else {
            binding.riwayatStunting.setText("Status Stunting: Unknown");
        }
    }

    @Override
    public void onItemClick(DevelopmentData developmentData, View view) {
        showAlertDialog(developmentData);
    }

    private void showAlertDialog(DevelopmentData developmentData) {
        AlertDialog.Builder builder = new AlertDialog.Builder(PerkembanganDetailActivity.this);
        builder.setTitle("Delete");
        builder.setMessage("Are you sure you want to delete?");

        builder.setPositiveButton("Yes", (dialog, which) -> {
            dialog.dismiss();

        });

        builder.setNegativeButton("No", (dialog, which) -> dialog.dismiss());
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
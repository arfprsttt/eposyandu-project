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

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.ActivityAnakDetailBinding;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ActivityAnakDetail extends AppCompatActivity implements BottomSheetAnakEditForm.OnItemClickListener{
    private ActivityAnakDetailBinding binding;
    private LoadingDialog loadingDialog;
    private  BottomSheetAnakEditForm bottomSheetFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAnakDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadingDialog = new LoadingDialog(ActivityAnakDetail.this);

        Intent intent = getIntent();
        if(intent.hasExtra("childData")){
            ChildData childData = (ChildData) intent.getSerializableExtra("childData");
            initView(childData);
        }else{
            finish();
        }
    }

    private void initView(ChildData childData) {
        bottomSheetFragment = new BottomSheetAnakEditForm(ActivityAnakDetail.this, childData);
        bottomSheetFragment.setOnItemClickListener(this);

        binding.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetFragment.show(getSupportFragmentManager(), "BottomSheetAnakEditForm");
            }
        });
        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        binding.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(childData);
            }
        });

        binding.tvAnak.setText(childData.getNamaAnak());
        binding.tvJenisKelamin.setText(childData.getJenisKelamin());
        binding.tvTanggalLahir.setText(childData.getTanggalLahir());
        binding.tvTempatLahir.setText(childData.getTempatLahir());
    }

    private void showAlertDialog(ChildData childData) {
        AlertDialog.Builder builder = new AlertDialog.Builder(ActivityAnakDetail.this);
        builder.setTitle("Delete");
        builder.setMessage("Are you sure you want to delete?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                deleteChildData(childData.getId());
            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void deleteChildData(int childId) {
        loadingDialog.startLoadingDialog();
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        String authToken = new SessionManager(getApplicationContext()).getAuthToken();

        Call<ApiResponse> call = apiInterface.deleteChild((childId), "Bearer " + authToken);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        Log.i("deleteChildData", "Child data deleted successfully: " + response.body().getMessage());
                        Toast.makeText(ActivityAnakDetail.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();

                        // Navigasi kembali ke daftar anak atau refresh UI
                        Intent intent = new Intent(ActivityAnakDetail.this, DataAnak.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                    } else {
                        Log.e("deleteChildData", "Failed to delete child data: " + response.body().getMessage());
                        Toast.makeText(ActivityAnakDetail.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.e("deleteChildData", "Failed to delete child data. Response not successful or body is null.");
                    Toast.makeText(ActivityAnakDetail.this, "Failed to delete child data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Log.e("deleteChildData", "API call failed: " + t.getMessage(), t);
                Toast.makeText(ActivityAnakDetail.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onItemClicked(ChildData childData, View view) {
        updateChildData(childData.getId(), childData.getNamaAnak(), childData.getTempatLahir(), childData.getTanggalLahir(), childData.getJenisKelamin());
    }

    private void updateChildData(int childId, String namaAnak, String tempatLahir, String tanggalLahir, String jenisKelamin) {
        loadingDialog.startLoadingDialog();
        // Log input parameters
        Log.d("updateChildData", "Updating child data with ID: " + childId);
        Log.d("updateChildData", "Nama Anak: " + namaAnak);
        Log.d("updateChildData", "Tempat Lahir: " + tempatLahir);
        Log.d("updateChildData", "Tanggal Lahir: " + tanggalLahir);
        Log.d("updateChildData", "Jenis Kelamin: " + jenisKelamin);
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        ChildData childData = new ChildData(namaAnak, tempatLahir, tanggalLahir, jenisKelamin);
        String authToken = new SessionManager(getApplicationContext()).getAuthToken();
        Call<ApiResponse> call = apiInterface.updateChild(childId, "Bearer " + authToken, childData);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        Log.i("updateChildData", "API Response: " + response.body().getMessage());
                        Toast.makeText(ActivityAnakDetail.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();

                        // Navigasi kembali ke daftar anak
                        Intent intent = new Intent(ActivityAnakDetail.this, DataAnak.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                    } else {
                        Log.e("updateChildData", "Failed to update child data. " + response.body().getMessage());
                        Toast.makeText(ActivityAnakDetail.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    try {
                        String errorBody = response.errorBody().string();
                        Log.e("updateChildData", "Failed to update child data. Error body: " + errorBody);
                        Toast.makeText(ActivityAnakDetail.this, "Failed to update child data. Error: " + errorBody, Toast.LENGTH_SHORT).show();
                    } catch (IOException e) {
                        e.printStackTrace();
                        Log.e("updateChildData", "Failed to parse error body.", e);
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                // Log the error
                Log.e("updateChildData", "API call failed: " + t.getMessage(), t);
                Toast.makeText(ActivityAnakDetail.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
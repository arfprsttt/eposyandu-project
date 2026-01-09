package com.example.eposyanduta;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.eposyanduta.databinding.ActivityRegisterBinding;

import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private LoadingDialog loadingDialog;
    private int year, month, day;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        loadingDialog = new LoadingDialog(RegisterActivity.this);

        final Calendar calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH);
        day = calendar.get(Calendar.DAY_OF_MONTH);

        binding.editTextTgl.setOnClickListener(view1 -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RegisterActivity.this,
                    (datePicker, year1, monthOfYear, dayOfMonth) -> {
                        Calendar selectedDate = Calendar.getInstance();
                        selectedDate.set(year1, monthOfYear, dayOfMonth);

                        SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                        SimpleDateFormat apiFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

                        String displayDate = displayFormat.format(selectedDate.getTime());
                        String apiDate = apiFormat.format(selectedDate.getTime());

                        binding.editTextTgl.setText(displayDate);
                        binding.editTextTgl.setTag(apiDate); // Store the api format date in the tag
                    },
                    year, month, day);
            datePickerDialog.show();
        });

        binding.tvKeLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });

        binding.editTextNama.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {  // Check when focus leaves
                String nama = binding.editTextNama.getText().toString().trim();
                if (nama.isEmpty()) {
                    binding.editTextNama.setError(getString(R.string.field_cant_be_empty_error));
                } else if (!nama.matches("[a-zA-Z ]+")) {
                    binding.editTextNama.setError("Nama hanya boleh mengandung huruf");
                }
            }
        });

        binding.buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Reset error messages
                binding.editTextNama.setError(null);
                binding.editTextEmail.setError(null);
                binding.editTextPassword.setError(null);
                binding.editTextTgl.setError(null);
                binding.editTextHP.setError(null);
                binding.editTextPekerjaan.setError(null);
                binding.editTextAlamat.setError(null);

                String nama = binding.editTextNama.getText().toString().trim();
                String pekerjaanUser = binding.editTextPekerjaan.getText().toString().trim();

                // First validate the name field
                if (nama.isEmpty()) {
                    binding.editTextNama.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextNama.requestFocus();
                    return;
                } else if (!nama.matches("[a-zA-Z ]+")) {
                    binding.editTextNama.setError("Nama hanya boleh mengandung huruf");
                    binding.editTextNama.requestFocus();
                    return;
                }

                // Validate other fields if name is correct
                if (binding.editTextEmail.getText() == null || binding.editTextEmail.getText().toString().isEmpty()) {
                    binding.editTextEmail.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextEmail.requestFocus();
                } else if (binding.editTextPassword.getText() == null || binding.editTextPassword.getText().toString().isEmpty()) {
                    binding.editTextPassword.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextPassword.requestFocus();
                } else if (binding.editTextTgl.getText() == null || binding.editTextTgl.getText().toString().isEmpty()) {
                    binding.editTextTgl.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextTgl.requestFocus();
                } else if (binding.editTextHP.getText() == null || binding.editTextHP.getText().toString().isEmpty()) {
                    binding.editTextHP.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextHP.requestFocus();
                } else if (pekerjaanUser.isEmpty()) {
                    binding.editTextPekerjaan.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextPekerjaan.requestFocus();
                } else if (!pekerjaanUser.matches("[a-zA-Z ]+")) {  // Validasi hanya huruf dan spasi
                    binding.editTextPekerjaan.setError("Pekerjaan hanya boleh mengandung huruf");
                    binding.editTextPekerjaan.requestFocus();
                } else if (binding.editTextAlamat.getText() == null || binding.editTextAlamat.getText().toString().isEmpty()) {
                    binding.editTextAlamat.setError(getString(R.string.field_cant_be_empty_error));
                    binding.editTextAlamat.requestFocus();
                } else if (!Patterns.EMAIL_ADDRESS.matcher(binding.editTextEmail.getText().toString()).matches()) {
                    binding.editTextEmail.setError(getString(R.string.email_must_valid));
                    binding.editTextEmail.requestFocus();
                } else {
                    // Start loading and call registerUser
                    loadingDialog.startLoadingDialog();

                    String nama_user = binding.editTextNama.getText().toString();
                    String email = binding.editTextEmail.getText().toString();
                    String password = binding.editTextPassword.getText().toString();
                    String tanggal_lahir = (String) binding.editTextTgl.getTag();
                    String hp = binding.editTextHP.getText().toString();
                    String pekerjaan = pekerjaanUser;
                    String alamat = binding.editTextAlamat.getText().toString();

                    registerUser(nama_user, email, password, tanggal_lahir, hp, pekerjaan, alamat);
                }
            }
        });

    }

    private void registerUser(String nama_user, String email, String password, String tanggal_lahir, String hp, String pekerjaan, String alamat) {
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.registerUser(nama_user, email, password, tanggal_lahir, hp, pekerjaan, alamat);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        makeToast("Registrasi Berhasil");
                        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                        finish();
                    } else {
                        makeToast(apiResponse.getData().toString());
                    }
                } else {
                    try {
                        // Parse error response
                        String errorBody = response.errorBody().string();
                        JSONObject jsonObject = new JSONObject(errorBody);
                        String errorMessage = jsonObject.getString("data");
                        makeToast(errorMessage);
                    } catch (Exception e) {
                        makeToast("Registration failed: " + response.message());
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                loadingDialog.dismissDialog();
                Log.e("register", "Error: " + t.getMessage());
                makeToast("Error: " + t.getMessage());
            }
        });
    }

    private void makeToast(String msg) {
        Toast.makeText(RegisterActivity.this, msg, Toast.LENGTH_SHORT).show();
    }
}
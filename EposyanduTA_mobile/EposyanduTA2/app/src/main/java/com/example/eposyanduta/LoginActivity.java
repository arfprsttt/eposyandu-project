package com.example.eposyanduta;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.eposyanduta.data.User;
import com.example.eposyanduta.databinding.ActivityLoginBinding;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    private LoadingDialog loadingDialog;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private boolean isPasswordVisible = false;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize view binding
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Inisialisasi SharedPreferences
        sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        editor = sharedPreferences.edit();
        // Inisialisasi ProgressDialog
        loadingDialog = new LoadingDialog(LoginActivity.this);

        // Toggle password visibility
        binding.editTextPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
        binding.editTextPassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                int drawableWidth = binding.editTextPassword.getCompoundDrawables()[2].getBounds().width();
                if (event.getRawX() >= (binding.editTextPassword.getRight() - drawableWidth)) {
                    togglePasswordVisibility();
                    return true;
                }
            }
            return false;
        });

        binding.tvBuatakun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });

        binding.buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = binding.editTextEmail.getText().toString().trim();
                String password = binding.editTextPassword.getText().toString().trim();
                boolean remember = binding.checkBoxRememberToken.isChecked();

                // Log untuk memeriksa nilai checkbox Remember Me
                Log.d("LoginActivity", "Checkbox Remember Me: " + remember);

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Masukan Email dan Password", Toast.LENGTH_SHORT).show();
                } else {
                    // Tampilkan loading dialog sebelum proses login dimulai
                    loadingDialog.startLoadingDialog();
                    loginUser(email, password, remember);
                }
            }
        });
    }

    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            binding.editTextPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.editTextPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
        } else {
            binding.editTextPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.editTextPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_off_24, 0);
        }
        isPasswordVisible = !isPasswordVisible;
        binding.editTextPassword.setSelection(binding.editTextPassword.getText().length()); // Move cursor to end
    }

    private void loginUser(String email, String password, boolean remember) {
        // Convert boolean remember to string "true" or "false"
        String rememberToken = remember ? "true" : "false";

        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        Call<ApiResponse> call = apiInterface.loginUser(email, password, rememberToken);
        // Eksekusi panggilan API secara asinkron menggunakan enqueue
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                // Sembunyikan loading dialog setelah login selesai
                loadingDialog.dismissDialog();
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess()) {
                        LinkedTreeMap<String, Object> dataMap = (LinkedTreeMap<String, Object>) apiResponse.getData();
                        // Mengambil objek User dari dataMap
                        Gson gson = new Gson();
                        String jsonData = gson.toJson(dataMap.get("user"));
                        User user = gson.fromJson(jsonData, User.class);
                        // Ambil auth_token dan remember_token
                        String authToken = (String) dataMap.get("access_token");
                        String rememberToken = (String) dataMap.get("remember_token");
                        // Simpan data user dan token di SessionManager
                        SessionManager sessionManager = new SessionManager(getApplicationContext());
                        sessionManager.setLogin(true);
                        sessionManager.setEmail(email);
                        sessionManager.setKeyUserId(user.getId());
                        sessionManager.setAuthToken(authToken);
                         //Simpan remember_token dan userId jika checkbox Remember Me diaktifkan
                        if (remember) {
                            sessionManager.setRememberToken(rememberToken);
                        } else {
                            sessionManager.clearRememberToken();
                        }
                        // Simpan sesi dengan durasi yang diinginkan (misalnya 24 jam)
                        long sessionDurationInMillis = 2 * 60 * 1000;
                        sessionManager.createLoginSession(authToken, sessionDurationInMillis);

                        Toast.makeText(LoginActivity.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
                        redirectToMainActivity();
                    } else {
                        // Tampilkan pesan login gagal jika ada
                        Toast.makeText(LoginActivity.this, "Login Gagal: " + apiResponse.getData().toString(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    handleLoginError(response);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                // Sembunyikan loading dialog saat terjadi error
                loadingDialog.dismissDialog();
                Toast.makeText(LoginActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleLoginError(Response<ApiResponse> response) {
        if (response.code() == 401) {
            // Tampilkan pesan error khusus jika email atau password salah
            Toast.makeText(LoginActivity.this, "Email atau password salah.", Toast.LENGTH_SHORT).show();
        } else {
            try {
                // Parsing error message jika ada error selain 401
                String errorBody = response.errorBody().string();
                JSONObject jsonObject = new JSONObject(errorBody);
                String errorMessage = jsonObject.optString("message", "Login gagal.");
                Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(LoginActivity.this, "Terjadi kesalahan: " + response.message(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void redirectToMainActivity() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
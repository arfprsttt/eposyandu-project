package com.example.eposyanduta;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eposyanduta.databinding.ActivityBmiactivityBinding;
import com.example.eposyanduta.databinding.DialogBmiDisplayBinding;

public class BMIActivity extends AppCompatActivity {

    private ActivityBmiactivityBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBmiactivityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        binding.btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.etBeratBadan.setError(null);
                binding.etTinggiBadan.setError(null);
                binding.etUsia.setError(null);

                if (binding.etTinggiBadan.getText() == null || binding.etTinggiBadan.getText().toString().isEmpty()) {
                    binding.etTinggiBadan.setError(getString(R.string.field_cant_be_empty_error));
                    binding.etTinggiBadan.requestFocus();
                } else if (binding.etBeratBadan.getText() == null || binding.etBeratBadan.getText().toString().isEmpty()) {
                    binding.etBeratBadan.setError(getString(R.string.field_cant_be_empty_error));
                    binding.etBeratBadan.requestFocus();
                } else if (binding.etUsia.getText() == null || binding.etUsia.getText().toString().isEmpty()) {
                    binding.etUsia.setError(getString(R.string.field_cant_be_empty_error));
                    binding.etUsia.requestFocus();
                } else {
                    showDialog();
                }
            }
        });
    }

    private void showDialog() {
        DialogBmiDisplayBinding mAuthAlertDialogView = DialogBmiDisplayBinding.inflate(getLayoutInflater());
        FullWithDialog mAuthAlertDialog = new FullWithDialog(BMIActivity.this, R.style.FullscreenDialog);
        if (mAuthAlertDialog != null) {
            mAuthAlertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            mAuthAlertDialog.setCancelable(false);
            mAuthAlertDialog.setContentView(mAuthAlertDialogView.getRoot());
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
            lp.copyFrom(mAuthAlertDialog.getWindow().getAttributes());
            lp.width = WindowManager.LayoutParams.MATCH_PARENT;
            lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
            lp.dimAmount = 0.6f;
            mAuthAlertDialog.show();
            mAuthAlertDialog.getWindow().setAttributes(lp);
            Window window = mAuthAlertDialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                mAuthAlertDialog.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            }

            float weight = Float.parseFloat(binding.etBeratBadan.getText().toString());
            float height = Float.parseFloat(binding.etTinggiBadan.getText().toString());
            int age = Integer.parseInt(binding.etUsia.getText().toString());
            String gender = binding.spinnerGender.getSelectedItem().toString();

            // Menghitung BMI
            double heightM = (height / 100.0);
            double bmi = weight / (heightM * heightM);
            String roundedBMI = String.format("%.2f", bmi);

            // Menentukan kategori BMI berdasarkan usia dan jenis kelamin (harus menggunakan tabel persentil)
            String bmiCategory = getBMICategoryForChildren(bmi, age, gender);

            mAuthAlertDialogView.tvBMI.setText(roundedBMI);
            mAuthAlertDialogView.tvBMIKategori.setText(bmiCategory);

            mAuthAlertDialogView.ivClose.setOnClickListener(view -> mAuthAlertDialog.dismiss());
        }
    }

    private String getBMICategoryForChildren(double bmi, int age, String gender) {
        // Implementasi ini dapat dikembangkan lebih lanjut dengan menggunakan tabel persentil yang sesuai
        if (gender.equalsIgnoreCase("Laki-laki")) {
            return getBMICategoryLakilaki(bmi, age);
        } else if (gender.equalsIgnoreCase("Perempuan")) {
            return getBMICategoryPerempuan(bmi, age);
        } else {
            return "Kategori tidak diketahui";
        }
    }

    private String getBMICategoryPerempuan(double bmi, int age) {
        if (age <= 5) {
            if (bmi < 13.5) {
                return "Sangat Kurus";
            } else if (bmi < 14.5) {
                return "Kurus";
            } else if (bmi <= 17.5) {
                return "Normal";
            } else {
                return "Gemuk";
            }
        } else {
            if (bmi < 14) {
                return "Sangat Kurus";
            } else if (bmi < 15.5) {
                return "Kurus";
            } else if (bmi <= 19.5) {
                return "Normal";
            } else {
                return "Gemuk";
            }
        }
    }

    private String getBMICategoryLakilaki(double bmi, int age) {
        if (age <= 5) {
            if (bmi < 14) {
                return "Sangat Kurus";
            } else if (bmi < 15) {
                return "Kurus";
            } else if (bmi <= 17) {
                return "Normal";
            } else {
                return "Gemuk";
            }
        } else {
            if (bmi < 14.5) {
                return "Sangat Kurus";
            } else if (bmi < 16) {
                return "Kurus";
            } else if (bmi <= 19) {
                return "Normal";
            } else {
                return "Gemuk";
            }
        }
    }
}
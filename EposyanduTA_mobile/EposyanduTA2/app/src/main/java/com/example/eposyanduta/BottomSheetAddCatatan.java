package com.example.eposyanduta;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.eposyanduta.data.CatatanMotorik;
import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.BottomSheetAddCatatanBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BottomSheetAddCatatan extends BottomSheetDialogFragment {

    private BottomSheetAddCatatanBinding binding;
    private Calendar calendar;
    private ChildData selectedChild;
    private OnCatatanAddedListener listener;
    private CatatanMotorik existingCatatanMotorik;

    public static BottomSheetAddCatatan newInstance(ChildData childData, CatatanMotorik catatanMotorik) {
        BottomSheetAddCatatan fragment = new BottomSheetAddCatatan();
        Bundle args = new Bundle();
        args.putSerializable("childData", childData); // Pastikan ChildData implements Serializable
        args.putSerializable("catatan_motorik", catatanMotorik); // Mengoper CatatanMotorik
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            selectedChild = (ChildData) getArguments().getSerializable("childData");
            existingCatatanMotorik = (CatatanMotorik) getArguments().getSerializable("catatan_motorik");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetAddCatatanBinding.inflate(inflater, container, false);
        View view = binding.getRoot();

        // Inisialisasi Calendar
        calendar = Calendar.getInstance();

        // Atur field jika dalam mode update
        if (existingCatatanMotorik != null) {
            binding.etTanggalCatatan.setText(existingCatatanMotorik.getTanggal_catatan());
            binding.etCatatan.setText(existingCatatanMotorik.getCatatan());
        }

        binding.closeBtn.setOnClickListener(v -> dismiss());
        binding.etTanggalCatatan.setOnClickListener(v -> showDatePickerDialog());
        binding.btnSimpanCatatan.setOnClickListener(v -> simpanCatatan());

        // Validasi input saat pengguna mengetik di catatan
        binding.etCatatan.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // Tidak perlu implementasi di sini
            }
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                validateForm();
            }

            @Override
            public void afterTextChanged(Editable editable) {
                // Tidak perlu implementasi di sini
            }
        });

        return view;
    }

    // Method untuk menampilkan date picker dialog
    private void showDatePickerDialog() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(),
                (view1, year, monthOfYear, dayOfMonth) -> {
                    Calendar selectedDate = Calendar.getInstance();
                    selectedDate.set(year, monthOfYear, dayOfMonth);

                    // Format tanggal sesuai dengan format yang diinginkan
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()); // Menggunakan format yang sama seperti di backend
                    String formattedDate = dateFormat.format(selectedDate.getTime());

                    // Mengatur tanggal ke EditText dan menyimpan tanggal sebagai tag
                    binding.etTanggalCatatan.setText(formattedDate);
                    binding.etTanggalCatatan.setTag(formattedDate); // Simpan tanggal sebagai tag
                },
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    public void setOnCatatanAddedListener(OnCatatanAddedListener listener) {
        this.listener = listener;
    }

    public interface OnCatatanAddedListener {
        void onCatatanAdded();
    }

    // Method untuk menyimpan catatan
    private void simpanCatatan() {
        String tanggalCatatan = binding.etTanggalCatatan.getText().toString();
        String catatan = binding.etCatatan.getText().toString();

        if (tanggalCatatan.isEmpty() || catatan.isEmpty()) {
            Toast.makeText(getContext(), "Harap lengkapi semua data.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isUpdate = existingCatatanMotorik != null;
        ApiInterface apiInterface = ApiConfig.getRetrofitInstance().create(ApiInterface.class);
        SessionManager sessionManager = new SessionManager(getContext());
        String authToken = sessionManager.getAuthToken();

        // Log ID yang akan dikirim
        int catatanId = isUpdate ? existingCatatanMotorik.getId() : 0; // 0 jika tidak update

        Call<ApiResponse> call;
        if (isUpdate) {
            call = apiInterface.updateCatatan("Bearer " + authToken, existingCatatanMotorik.getId(), tanggalCatatan, catatan);
        } else {
            call = apiInterface.createCatatan("Bearer " + authToken, selectedChild.getId(), tanggalCatatan, catatan);
        }

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        if (listener != null) {
                            listener.onCatatanAdded();
                        }
                        Toast.makeText(getContext(), "Catatan berhasil disimpan.", Toast.LENGTH_SHORT).show();
                        dismiss();
                    } else {
                        Toast.makeText(getContext(), response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Gagal menyimpan catatan.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    // Method untuk validasi form, aktifkan tombol simpan hanya jika semua field sudah terisi
    private void validateForm() {
        boolean isFormValid = !binding.etTanggalCatatan.getText().toString().isEmpty()
                && !binding.etCatatan.getText().toString().isEmpty();
        binding.btnSimpanCatatan.setEnabled(isFormValid);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Membersihkan binding ketika view dihancurkan
    }

    public void setCatatanMotorik(CatatanMotorik catatanMotorik) {
        binding.etCatatan.setText(catatanMotorik.getCatatan());
        binding.etTanggalCatatan.setText(catatanMotorik.getCatatan());


        // Set field lainnya sesuai kebutuhan
    }

}

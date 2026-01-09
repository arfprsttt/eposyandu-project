package com.example.eposyanduta;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.BottomSheetAnakFormBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class BottomSheetAnakForm extends BottomSheetDialogFragment {

    private BottomSheetAnakFormBinding bottomSheetBinding;
    private int year, month, day;
    private Context context;
    private OnItemClickListener onItemClickListener;

    public interface OnItemClickListener {
        void onItemClicked(ChildData childData, View view);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        bottomSheetBinding = BottomSheetAnakFormBinding.inflate(inflater, container, false);
        return bottomSheetBinding.getRoot();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
    }

    private void initButton() {
        ArrayAdapter<CharSequence> staticAdapter = ArrayAdapter
                .createFromResource(context, R.array.jenis_kelamin,
                        android.R.layout.simple_spinner_item);
        staticAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bottomSheetBinding.etJenisKelamin.setAdapter(staticAdapter);

        final Calendar calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH);
        day = calendar.get(Calendar.DAY_OF_MONTH);

        bottomSheetBinding.etTanggalLahir.setOnClickListener(view -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    context,
                    (view1, year, monthOfYear, dayOfMonth) -> {

                        Calendar selectedDate = Calendar.getInstance();
                        selectedDate.set(year, monthOfYear, dayOfMonth);

                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()); // Use the same format as in the backend
                        String formattedDate = dateFormat.format(selectedDate.getTime());

                        bottomSheetBinding.etTanggalLahir.setText(formattedDate);
                        bottomSheetBinding.etTanggalLahir.setTag(formattedDate); // Save the date as tag
                    }, year, month, day);
            datePickerDialog.show();
        });

        bottomSheetBinding.btnTambahAnak.setOnClickListener(view -> {
            bottomSheetBinding.etNamaAnak.setError(null);
            bottomSheetBinding.etTempatLahir.setError(null);
            bottomSheetBinding.etTanggalLahir.setError(null);
            if (bottomSheetBinding.etNamaAnak.getText() == null || bottomSheetBinding.etNamaAnak.getText().toString().isEmpty()) {
                bottomSheetBinding.etNamaAnak.setError(getString(R.string.field_cant_be_empty_error));
                bottomSheetBinding.etNamaAnak.requestFocus();
            } else if (bottomSheetBinding.etTempatLahir.getText() == null || bottomSheetBinding.etTempatLahir.getText().toString().isEmpty()) {
                bottomSheetBinding.etTempatLahir.setError(getString(R.string.field_cant_be_empty_error));
                bottomSheetBinding.etTempatLahir.requestFocus();
            } else if (bottomSheetBinding.etTanggalLahir.getText() == null || bottomSheetBinding.etTanggalLahir.getText().toString().isEmpty()) {
                bottomSheetBinding.etTanggalLahir.setError(getString(R.string.field_cant_be_empty_error));
                bottomSheetBinding.etTanggalLahir.requestFocus();
            } else {
                String namaAnak = bottomSheetBinding.etNamaAnak.getText().toString();
                String tempatLahir = bottomSheetBinding.etTempatLahir.getText().toString();
                String tanggalLahir = bottomSheetBinding.etTanggalLahir.getText().toString();
                String jenisKelamin = bottomSheetBinding.etJenisKelamin.getSelectedItem().toString();

                // Send the data back to the activity via the listener
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClicked(new ChildData(namaAnak, tempatLahir, tanggalLahir, jenisKelamin), view);
                }
                dismiss();
            }
        });
    }

    // Fungsi untuk menutup Bottom Sheet
    public void closeBottomSheet() {
        dismiss();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initButton();
        bottomSheetBinding.closeBtn.setOnClickListener(v -> dismiss());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        bottomSheetBinding = null;
    }
}
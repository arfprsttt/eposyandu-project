package com.example.eposyanduta;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.eposyanduta.data.ChildData;
import com.example.eposyanduta.databinding.BottomSheetAnakFormBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class BottomSheetAnakEditForm extends BottomSheetDialogFragment {
    private BottomSheetAnakFormBinding bottomSheetBinding;
    private int year, month, day;
    private Context contexts;
    private ChildData currentChild;
    private BottomSheetAnakEditForm.OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(BottomSheetAnakEditForm.OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public BottomSheetAnakEditForm(Context contexts, ChildData currentChild) {
        this.contexts = contexts;
        this.currentChild = currentChild;
    }

    @NonNull
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
        bottomSheetBinding = BottomSheetAnakFormBinding.inflate(inflater, container, false);
        initButton();
        return bottomSheetBinding.getRoot();
    }

    private void initButton() {
        // Populate fields with existing child data
        bottomSheetBinding.etNamaAnak.setText(currentChild.getNamaAnak());
        bottomSheetBinding.etTempatLahir.setText(currentChild.getTempatLahir());

        // Setup spinner for gender
        ArrayAdapter<CharSequence> staticAdapter = ArrayAdapter.createFromResource(contexts,
                R.array.jenis_kelamin, android.R.layout.simple_spinner_item);
        staticAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bottomSheetBinding.etJenisKelamin.setAdapter(staticAdapter);

        if (currentChild.getJenisKelamin() != null) {
            int spinnerPosition = staticAdapter.getPosition(currentChild.getJenisKelamin());
            bottomSheetBinding.etJenisKelamin.setSelection(spinnerPosition);
        }
        // Date handling
        setupDatePicker();

        // Save button logic
        bottomSheetBinding.btnTambahAnak.setOnClickListener(view -> {
            // Clear previous errors
            clearErrors();

            if (validateInputs()) {
                ChildData childData = new ChildData();
                childData.setNamaAnak(bottomSheetBinding.etNamaAnak.getText().toString());
                childData.setTempatLahir(bottomSheetBinding.etTempatLahir.getText().toString());
                childData.setTanggalLahir(bottomSheetBinding.etTanggalLahir.getText().toString());
                childData.setJenisKelamin(bottomSheetBinding.etJenisKelamin.getSelectedItem().toString());
                childData.setId(currentChild.getId());

                if (onItemClickListener != null) {
                    onItemClickListener.onItemClicked(childData, view);
                }
            }
        });
    }

    private boolean validateInputs() {
        if (bottomSheetBinding.etNamaAnak.getText().toString().isEmpty()) {
            bottomSheetBinding.etNamaAnak.setError(getString(R.string.field_cant_be_empty_error));
            bottomSheetBinding.etNamaAnak.requestFocus();
            return false;
        } else if (bottomSheetBinding.etTempatLahir.getText().toString().isEmpty()) {
            bottomSheetBinding.etTempatLahir.setError(getString(R.string.field_cant_be_empty_error));
            bottomSheetBinding.etTempatLahir.requestFocus();
            return false;
        } else if (bottomSheetBinding.etTanggalLahir.getText().toString().isEmpty()) {
            bottomSheetBinding.etTanggalLahir.setError(getString(R.string.field_cant_be_empty_error));
            bottomSheetBinding.etTanggalLahir.requestFocus();
            return false;
        }
        return true;
    }

    private void clearErrors() {
        bottomSheetBinding.etNamaAnak.setError(null);
        bottomSheetBinding.etTempatLahir.setError(null);
        bottomSheetBinding.etTanggalLahir.setError(null);
    }

    private void setupDatePicker() {
        SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        try {
            Date date = originalFormat.parse(currentChild.getTanggalLahir());
            if (date != null) {
                // Set text to display format
                bottomSheetBinding.etTanggalLahir.setText(displayFormat.format(date));

                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                year = calendar.get(Calendar.YEAR);
                month = calendar.get(Calendar.MONTH);
                day = calendar.get(Calendar.DAY_OF_MONTH);
            }

            bottomSheetBinding.etTanggalLahir.setOnClickListener(view -> {
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        contexts,
                        (view1, selectedYear, selectedMonth, selectedDay) -> {
                            Calendar selectedDate = Calendar.getInstance();
                            selectedDate.set(selectedYear, selectedMonth, selectedDay);

                            // Display date in display format
                            bottomSheetBinding.etTanggalLahir.setText(displayFormat.format(selectedDate.getTime()));

                            // Store date in original format for submission
                            String dateToSubmit = originalFormat.format(selectedDate.getTime());
                            currentChild.setTanggalLahir(dateToSubmit);
                        }, year, month, day);
                datePickerDialog.show();
            });

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public interface OnItemClickListener {
        void onItemClicked(ChildData childData, View view);
    }
    // Fungsi untuk menutup Bottom Sheet
    public void closeBottomSheet() {
        dismiss();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bottomSheetBinding.closeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                closeBottomSheet();
            }
        });
    }
}

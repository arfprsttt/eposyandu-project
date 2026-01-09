package com.example.eposyanduta;

import com.github.mikephil.charting.formatter.ValueFormatter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AxisDateFormatter extends ValueFormatter {
    private String[] mValues;

    public AxisDateFormatter(String[] values) {
        // Pastikan mValues tidak null untuk menghindari NullPointerException
        this.mValues = values != null ? values : new String[0];
    }

    @Override
    public String getFormattedValue(float value) {
        if (value >= 0 && mValues.length > (int) value ) {
            return formatDate(mValues[(int) value]);
        } else {
            return "";
        }
    }

    private String formatDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return "Invalid Date"; // Atur nilai fallback jika dateStr null atau kosong
        }
        SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat targetFormat = new SimpleDateFormat("dd MMM", Locale.getDefault());
        try {
            Date date = originalFormat.parse(dateStr);
            return targetFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return dateStr;
        }
    }
}

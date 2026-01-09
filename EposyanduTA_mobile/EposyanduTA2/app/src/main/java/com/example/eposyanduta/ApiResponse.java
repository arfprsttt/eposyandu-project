package com.example.eposyanduta;

import com.google.gson.annotations.SerializedName;

public class ApiResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("data")
    private Object data;

    @SerializedName("message")  // Pastikan field ini sesuai dengan JSON dari server
    private String message;

    public boolean isSuccess() {

        return success;
    }

    public Object getData() {

        return data;
    }

    // Tambahkan getter untuk message
    public String getMessage() {
        return message;
    }
}

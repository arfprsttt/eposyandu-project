package com.example.eposyanduta.data;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("users_id")
    private int id;

    @SerializedName("nama_user")
    private String nama_user;

    @SerializedName("email")
    private String email;

    @SerializedName("tanggal_lahir")
    private String tanggal_lahir;

    @SerializedName("hp")
    private String hp;

    @SerializedName("pekerjaan")
    private String pekerjaan;

    @SerializedName("alamat")
    private String alamat;


    // Getters and Setters
    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getNamaUser() {
        return nama_user;
    }

    public void setNamaUser(String nama_user) {
        this.nama_user = nama_user;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTanggalLahir() {
        return tanggal_lahir;
    }

    public void setTanggalLahir(String tanggalLahir) {
        this.tanggal_lahir = tanggal_lahir;
    }

    public String getNoHp() {
        return hp;
    }

    public void setNoHp(String noHp) {
        this.hp = hp;
    }

    public String getPekerjaan() {
        return pekerjaan;
    }

    public void setPekerjaan(String pekerjaan) {
        this.pekerjaan = pekerjaan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}

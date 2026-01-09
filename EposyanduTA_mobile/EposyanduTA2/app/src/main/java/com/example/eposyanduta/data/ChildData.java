package com.example.eposyanduta.data;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ChildData implements Serializable {

    @SerializedName("anaks_id")
    private int id;

    @SerializedName("nama_anak")
    private String namaAnak;

    @SerializedName("tempat_lahir")
    private String tempatLahir;

    @SerializedName("tanggal_lahir")
    private String tanggalLahir;

    @SerializedName("jenis_kelamin")
    private String jenisKelamin;

    @SerializedName("status_stunting")
    private String statusStunting;

    @SerializedName("users_id")
    private int userId;

    // Konstruktor default
    public ChildData() {
    }
    // Constructor
    public ChildData(String namaAnak, String tempatLahir, String tanggalLahir, String jenisKelamin) {
        this.namaAnak = namaAnak;
        this.tempatLahir = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.jenisKelamin = jenisKelamin;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getNamaAnak() {
        return namaAnak;
    }

    public void setNamaAnak(String namaAnak) {
        this.namaAnak = namaAnak;
    }

    public String getTempatLahir() {
        return tempatLahir;
    }

    public void setTempatLahir(String tempatLahir) {
        this.tempatLahir = tempatLahir;
    }

    public String getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(String tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getStatusStunting() { return statusStunting; }

    public void setStatusStunting(String statusStunting) { this.statusStunting = statusStunting; }

}

package com.example.eposyanduta.data;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Article implements Serializable {
    @SerializedName("artikels_id")
    private int id;
    @SerializedName("judul_artikel")
    private String judulArtikel;
    @SerializedName("penulis")
    private String penulis;
    @SerializedName("tanggal_artikel")
    private String tanggalArtikel;
    @SerializedName("deskripsi")
    private String deskripsi;
    @SerializedName("image_url")
    private String imageUrl;
    @SerializedName("kategoris_id")
    private int kategoriId;

    private Kategori kategori;

    public Article(String judulArtikel, String penulis, String tanggalArtikel, String deskripsi, String imageUrl, int kategoriId) {
        this.judulArtikel = judulArtikel;
        this.penulis = penulis;
        this.tanggalArtikel = tanggalArtikel;
        this.deskripsi = deskripsi;
        this.imageUrl = imageUrl;
        this.kategoriId = kategoriId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJudulArtikel() {
        return judulArtikel;
    }

    public void setJudulArtikel(String judulArtikel) {
        this.judulArtikel = judulArtikel;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getTanggalArtikel() {
        return tanggalArtikel;
    }

    public void setTanggalArtikel(String tanggalArtikel) {
        this.tanggalArtikel = tanggalArtikel;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getKategoriId() {
        return kategoriId;
    }

    public void setKategoriId(int kategoriId) {
        this.kategoriId = kategoriId;
    }

    public Kategori getKategori() { return kategori; }
    public void setKategori(Kategori kategori) { this.kategori = kategori; }
}

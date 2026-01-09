package com.example.eposyanduta.data;

import java.io.Serializable;

public class Jadwal implements Serializable {
    private int id;
    private String judul;
    private String tanggal_pemeriksaan;
    private String lokasi;
    private String keterangan;

    public Jadwal(int id, String judul, String tanggal_pemeriksaan, String lokasi, String keterangan) {
        this.id = id;
        this.judul = judul;
        this.tanggal_pemeriksaan = tanggal_pemeriksaan;
        this.lokasi = lokasi;
        this.keterangan = keterangan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public String getTanggal_pemeriksaan() {
        return tanggal_pemeriksaan;
    }

    public void setTanggal_pemeriksaan(String tanggal_pemeriksaan) {
        this.tanggal_pemeriksaan = tanggal_pemeriksaan;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}

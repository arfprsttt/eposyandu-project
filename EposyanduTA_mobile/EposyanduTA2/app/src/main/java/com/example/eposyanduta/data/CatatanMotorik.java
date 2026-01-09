package com.example.eposyanduta.data;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CatatanMotorik implements Serializable {

    @SerializedName("perkembangan_motoriks_id")
    private int id;
    @SerializedName("anaks_id")
    private int anak_id;
    @SerializedName("tanggal_catatan")
    private String tanggal_catatan;
    @SerializedName("catatan")
    private String catatan;

    private String namaAnak;

    public CatatanMotorik(int id, int anak_id, String tanggal_catatan, String catatan, String namaAnak) {
        this.id = id;
        this.anak_id = anak_id;
        this.tanggal_catatan = tanggal_catatan;
        this.catatan = catatan;
        this.namaAnak = namaAnak;
    }

    // Getter untuk namaAnak
    public String getNamaAnak() {
        return namaAnak;
    }

    // Setter untuk namaAnak
    public void setNamaAnak(String namaAnak) {
        this.namaAnak = namaAnak;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnak_id() {
        return anak_id;
    }

    public void setAnak_id(int anak_id) {
        this.anak_id = anak_id;
    }

    public String getTanggal_catatan() {
        return tanggal_catatan;
    }

    public void setTanggal_catatan(String tanggal_catatan) {
        this.tanggal_catatan = tanggal_catatan;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}

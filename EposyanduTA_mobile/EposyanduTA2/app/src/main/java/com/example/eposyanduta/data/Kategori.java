package com.example.eposyanduta.data;

import com.google.gson.annotations.SerializedName;

public class Kategori {
    @SerializedName("kategoris_id")
    private int id;
    @SerializedName("nama")
    private String nama;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }


    public Kategori(int id, String nama) {
        this.id = id;
        this.nama = nama;

    }


}

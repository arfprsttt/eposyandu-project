package com.example.eposyanduta.data;

public class DevelopmentData {
    private int id;
    private int anakId;
    private float usia;
    private float berat_perkembangan;
    private float tinggi_perkembangan;
    private float kepala_perkembangan;
    private String tanggal_perkembangan;
    private String status_stunting;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAnakId() { return anakId; }
    public void setAnakId(int anakId) { this.anakId = anakId; }

    public float getUsia() { return usia; }
    public void setUsia(float usia) { this.usia = usia; }

    public float getBeratPerkembangan() { return berat_perkembangan; }
    public void setBeratPerkembangan(float beratPerkembangan) { this.berat_perkembangan = beratPerkembangan; }

    public float getTinggiPerkembangan() { return tinggi_perkembangan; }
    public void setTinggiPerkembangan(float tinggiPerkembangan) { this.tinggi_perkembangan = tinggiPerkembangan; }

    public float getKepalaPerkembangan() { return kepala_perkembangan; }
    public void setKepalaPerkembangan(float kepalaPerkembangan) { this.kepala_perkembangan = kepalaPerkembangan; }

    public String getTglPerkembangan() { return tanggal_perkembangan; }
    public void setTglPerkembangan(String tglPerkembangan) { this.tanggal_perkembangan = tglPerkembangan; }

    public String getStatusStunting() { return status_stunting; }
    public void setStatusStunting(String statusStunting) { this.status_stunting = statusStunting; }
}

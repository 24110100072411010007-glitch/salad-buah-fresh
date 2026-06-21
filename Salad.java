package com.uas.padhilahsabiraaz_zahra.model;

import java.io.Serializable;

public class Salad implements Serializable {
    private int id;
    private String nama;
    private double harga;
    private String deskripsi;
    private String komposisi;
    private String gambar; // Menyimpan URI atau Path Gambar

    // Constructor
    public Salad(int id, String nama, double harga, String deskripsi, String komposisi, String gambar) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.deskripsi = deskripsi;
        this.komposisi = komposisi;
        this.gambar = gambar;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public String getKomposisi() { return komposisi; }
    public void setKomposisi(String komposisi) { this.komposisi = komposisi; }
    public String getGambar() { return gambar; }
    public void setGambar(String gambar) { this.gambar = gambar; }
}
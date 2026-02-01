/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
// Class Logistik sebagai turunan dari Peralatan
public class Logistik extends Peralatan {

    // ===== ATRIBUT DOMAIN (PRIVATE) =====
    private String kategori;
    private String tipe;
    private String satuan;   // contoh: pcs, set, unit

    // ===== CONSTRUCTOR UTAMA  =====
    public Logistik(String kode, String nama, double hargaSewa,
                    Status status, String kategori, String tipe, String satuan) {
        super(kode, nama, hargaSewa, status);
        this.kategori = kategori;
        this.tipe = tipe;
        this.satuan = satuan;
    }

    // ===== CONSTRUCTOR OVERLOADING  =====
    // AGAR TIDAK ERROR SAAT DIPANGGIL DARI MANAJEMEN
    public Logistik(String kode, String nama, double hargaSewa,
                    Status status, String kategori, String tipe) {
        super(kode, nama, hargaSewa, status);
        this.kategori = kategori;
        this.tipe = tipe;
        this.satuan = "pcs"; // default
    }

    // ===== METHOD TAMBAHAN 1 =====
    public String infoLogistik() {
        return tipe + " (" + kategori + ")";
    }

    // ===== METHOD TAMBAHAN 2 =====
    public void ubahSatuan(String satuanBaru) {
        this.satuan = satuanBaru;
    }

    // ===== IMPLEMENTASI ABSTRACT METHOD =====
    @Override
    public double hitungBiayaSewa(int hari) {
        return getHargaSewa() * hari;
    }

    // ===== OVERRIDE TAMPILAN =====
    @Override
    public void tampilkan() {
        System.out.println("[LOGISTIK]");
        System.out.println("Kode     : " + getKode());
        System.out.println("Nama     : " + getNama());
        System.out.println("Kategori : " + kategori);
        System.out.println("Tipe     : " + tipe);
        System.out.println("Satuan   : " + satuan);
        System.out.println("Harga    : Rp" + getHargaSewa() + "/hari");
        System.out.println("Status   : " + getStatus());
        System.out.println("---------------------------------");
    }
}

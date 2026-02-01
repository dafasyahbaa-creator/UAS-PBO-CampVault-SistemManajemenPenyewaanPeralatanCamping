/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
// Class relasi (Association)
// Penyewaan "memiliki" Peralatan
public class Penyewaan {

    private Peralatan barang;   // relasi ke class Peralatan
    private int lamaHari;
    private String namaPenyewa;

    // Constructor utama (berparameter)
    public Penyewaan(Peralatan barang, int lamaHari, String namaPenyewa) {
        this.barang = barang;
        this.lamaHari = lamaHari;
        this.namaPenyewa = namaPenyewa;
    }

    // Constructor overloading
    // digunakan agar tidak error saat pemanggilan
    public Penyewaan(Peralatan barang, int lamaHari) {
        this.barang = barang;
        this.lamaHari = lamaHari;
        this.namaPenyewa = "Umum";
    }

    public boolean validasiSewa() {
        return barang != null && lamaHari > 0 && barang.bisaDisewa();
    }

    public void ubahLamaHari(int hariBaru) {
        this.lamaHari = hariBaru;
    }

    // Menggunakan polymorphism
    public double hitungTotalBiaya() {
        return barang.hitungBiayaSewa(lamaHari);
    }
}

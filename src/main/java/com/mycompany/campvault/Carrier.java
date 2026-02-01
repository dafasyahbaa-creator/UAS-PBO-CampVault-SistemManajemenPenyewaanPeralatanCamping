/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
// Class Carrier sebagai turunan dari Peralatan
public class Carrier extends Peralatan {

    // ===== ATRIBUT PRIVATE =====
    private int volume;
    private String tipe;
    private int kapasitasBeban;

    // ===== CONSTRUCTOR BERPARAMETER =====
    public Carrier(String kode, String nama, double hargaSewa,
                   Status status, int volume, int kapasitasBeban) {
        super(kode, nama, hargaSewa, status);
        this.volume = volume;
        this.kapasitasBeban = kapasitasBeban;
        this.tipe = "Backpack";
    }

    // ===== METHOD TAMBAHAN 1 =====
    public String kategoriCarrier() {
        if (volume < 40) {
            return "Kecil";
        } else if (volume <= 60) {
            return "Sedang";
        } else {
            return "Besar";
        }
    }

    // ===== METHOD TAMBAHAN 2 =====
    public void ubahKapasitasBeban(int bebanBaru) {
        this.kapasitasBeban = bebanBaru;
    }

    // ===== IMPLEMENTASI ABSTRACT METHOD =====
    @Override
    public double hitungBiayaSewa(int hari) {
        return getHargaSewa() * hari;
    }

    // ===== TAMPIL DATA =====
    @Override
    public void tampilkan() {
        System.out.println("[CARRIER]");
        System.out.println("Kode            : " + getKode());
        System.out.println("Nama            : " + getNama());
        System.out.println("Volume          : " + volume + " L");
        System.out.println("Tipe            : " + tipe);
        System.out.println("Kapasitas Beban : " + kapasitasBeban + " kg");
        System.out.println("Kategori        : " + kategoriCarrier());
        System.out.println("Harga           : Rp" + getHargaSewa() + "/hari");
        System.out.println("Status          : " + getStatus());
        System.out.println("---------------------------------");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
public class Tenda extends Peralatan {

    // ===== ATRIBUT PRIVATE =====
    private int kapasitas;
    private String ukuran;
    private String bahan;  
    // ===== CONSTRUCTOR =====
    public Tenda(String kode, String nama, double hargaSewa,
                 Status status, int kapasitas) {
        super(kode, nama, hargaSewa, status);
        this.kapasitas = kapasitas;
        this.ukuran = "Standar";
        this.bahan = "Polyester";
    }

    // ===== METHOD TAMBAHAN 1 =====
    public String rekomendasiPemakai() {
        if (kapasitas <= 2) {
            return "Solo / Couple";
        } else if (kapasitas <= 4) {
            return "Tim Kecil";
        } else {
            return "Keluarga / Grup";
        }
    }

    // ===== METHOD TAMBAHAN 2 =====
    public void ubahUkuran(String ukuranBaru) {
        this.ukuran = ukuranBaru;
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        return getHargaSewa() * hari;
    }

    @Override
    public void tampilkan() {
        System.out.println("[TENDA]");
        System.out.println("Kode         : " + getKode());
        System.out.println("Nama         : " + getNama());
        System.out.println("Kapasitas    : " + kapasitas + " Orang");
        System.out.println("Rekomendasi  : " + rekomendasiPemakai());
        System.out.println("Ukuran       : " + ukuran);
        System.out.println("Bahan        : " + bahan);
        System.out.println("Harga        : Rp" + getHargaSewa() + "/hari");
        System.out.println("Status       : " + getStatus());
        System.out.println("---------------------------------");
    }
}

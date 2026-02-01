/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
import java.io.Serializable;

// Abstract class sebagai induk semua peralatan
public abstract class Peralatan implements StatusBarang, Serializable {

    // Atribut umum (enkapsulasi)
    private String kode;
    private String nama;
    private double hargaSewa;
    private Status status;

    // Constructor berparameter
    public Peralatan(String kode, String nama, double hargaSewa, Status status) {
        this.kode = kode;
        this.nama = nama;
        this.hargaSewa = hargaSewa;
        this.status = status;
    }

    // ===== GETTER & SETTER =====
    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaSewa() {
        return hargaSewa;
    }

    public Status getStatus() {
        return status;
    }

    public void setHargaSewa(double hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    // ===== METHOD TAMBAHAN =====

    // Mengecek apakah barang bisa disewa
    public boolean bisaDisewa() {
        return status == Status.TERSEDIA;
    }

    // Mengubah nama barang
    public void ubahNama(String namaBaru) {
        this.nama = namaBaru;
    }

    // Implementasi interface
    @Override
    public void cekStatus() {
        System.out.println("Status " + nama + " : " + status);
    }

    // Method untuk mengubah status barang
    @Override
    public void ubahStatus(Status status) {
        this.status = status;
    }

    // Abstract method 
    public abstract double hitungBiayaSewa(int hari);
    public abstract void tampilkan();
}

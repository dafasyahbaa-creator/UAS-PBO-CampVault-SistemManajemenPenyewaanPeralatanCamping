/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// ================= CLASS MANAJEMEN =================
// Class ini bertugas mengelola seluruh data Peralatan
// Menggunakan Aggregation (Manajemen -> banyak Peralatan)
public class ManajemenPeralatan {

    // Enkapsulasi: atribut dibuat private
    private ArrayList<Peralatan> listBarang = new ArrayList<>();
    private final String FILE_NAME = "data_sewa.dat";
    private Scanner input = new Scanner(System.in);

    // Mengecek apakah data kosong
    public boolean isEmpty() {
        return listBarang.isEmpty();
    }

    // ================= DATA AWAL =================
    // Data awal 
    public void dataAwal() {

        // TENDA
        listBarang.add(new Tenda("T001", "Tenda Dome 2P", 50000, Status.TERSEDIA, 2));
        listBarang.add(new Tenda("T002", "Tenda Dome 4P", 75000, Status.DISEWA, 4));
        listBarang.add(new Tenda("T003", "Tenda Family", 100000, Status.TERSEDIA, 6));

        // CARRIER 
        listBarang.add(new Carrier("C001", "Carrier Eiger", 40000, Status.TERSEDIA, 45, 15));
        listBarang.add(new Carrier("C002", "Carrier Consina", 60000, Status.DISEWA, 60, 25));
        listBarang.add(new Carrier("C003", "Carrier Rei", 55000, Status.TERSEDIA, 50, 20));

        // LOGISTIK
        listBarang.add(new Logistik("L001", "Sleeping Bag Polar", 30000,
                Status.TERSEDIA, "Perlengkapan Tidur", "Sleeping Bag", "pcs"));
        listBarang.add(new Logistik("L002", "Matras Alumunium", 20000,
                Status.TERSEDIA, "Alas Tidur", "Matras", "pcs"));
        listBarang.add(new Logistik("L003", "Kompor Portable", 25000,
                Status.DISEWA, "Peralatan Masak", "Kompor", "pcs"));
    }

    // ================= METHOD PENTING =================
    // Enkapsulasi: akses objek lewat method
    public Peralatan cariBarang(String kode) {
        for (Peralatan p : listBarang) {
            if (p.getKode().equalsIgnoreCase(kode)) {
                return p;
            }
        }
        return null;
    }

    // ================= TAMBAH DATA =================
    public void tambahData() {

        System.out.println("\nTambah Data");
        System.out.println("1. Tenda");
        System.out.println("2. Carrier");
        System.out.println("3. Logistik");
        System.out.print("Pilih Jenis : ");
        int jenis = input.nextInt();

        System.out.print("Kode Barang : ");
        String kode = input.next();

        input.nextLine();
        System.out.print("Nama Barang : ");
        String nama = input.nextLine();

        // ===== WRAPPER CLASS =====
        // Menggunakan Double sebagai Wrapper Class
        System.out.print("Harga Sewa : ");
        Double harga = Double.valueOf(input.next());

        if (jenis == 1) {
            // Wrapper Integer
            System.out.print("Kapasitas : ");
            Integer kapasitas = Integer.valueOf(input.next());

            listBarang.add(new Tenda(kode, nama, harga, Status.TERSEDIA, kapasitas));

        } else if (jenis == 2) {
            System.out.print("Volume (L) : ");
            Integer volume = Integer.valueOf(input.next());

            System.out.print("Kapasitas Beban (kg) : ");
            Integer kapasitasBeban = Integer.valueOf(input.next());

            listBarang.add(new Carrier(
                    kode, nama, harga, Status.TERSEDIA, volume, kapasitasBeban
            ));

        } else if (jenis == 3) {
            input.nextLine();
            System.out.print("Kategori : ");
            String kategori = input.nextLine();

            System.out.print("Tipe Logistik : ");
            String tipe = input.nextLine();

            System.out.print("Satuan : ");
            String satuan = input.nextLine();

            listBarang.add(new Logistik(
                    kode, nama, harga, Status.TERSEDIA, kategori, tipe, satuan
            ));
        }

        System.out.println("Data berhasil ditambahkan!");
    }

    // ================= MENU LAIN =================
    public void tampilData() {
        System.out.println("\n===== DAFTAR PERALATAN =====");
        for (Peralatan p : listBarang) {
            p.tampilkan(); // Polymorphism
        }
    }

    public void cariData() {
        System.out.print("Masukkan Kode Barang : ");
        String kode = input.next();

        Peralatan p = cariBarang(kode);
        if (p != null) {
            p.tampilkan();
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    public void ubahStatus() {
        System.out.print("Masukkan Kode Barang : ");
        String kode = input.next();

        Peralatan p = cariBarang(kode);
        if (p != null) {
            System.out.println("1. TERSEDIA");
            System.out.println("2. DISEWA");
            System.out.println("3. RUSAK");
            System.out.print("Pilih Status : ");
            int s = input.nextInt();

            p.ubahStatus(Status.values()[s - 1]);
            System.out.println("Status berhasil diubah!");
        } else {
            System.out.println("Barang tidak ditemukan!");
        }
    }

    public void cekStatus() {
        System.out.print("Masukkan Kode Barang : ");
        String kode = input.next();

        Peralatan p = cariBarang(kode);
        if (p != null) {
            p.cekStatus();
        } else {
            System.out.println("Barang tidak ditemukan!");
        }
    }

    public void hitungBiayaSewa() {
        System.out.print("Masukkan kode barang : ");
        String kode = input.next();

        Peralatan barang = cariBarang(kode);
        if (barang == null) {
            System.out.println("Barang tidak ditemukan!");
            return;
        }

        System.out.print("Lama sewa (hari) : ");
        int hari = input.nextInt();

        Penyewaan sewa = new Penyewaan(barang, hari);

        System.out.println("Total Biaya Sewa : Rp" + sewa.hitungTotalBiaya());
    }

    
    // ================= FILE HANDLING =================
    // Menyimpan data ke file
    public void saveData() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(listBarang);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data!");
        }
    }

    // Membaca data dari file
    public void loadData() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            listBarang = (ArrayList<Peralatan>) ois.readObject();
        } catch (Exception e) {
            listBarang = new ArrayList<>();
        }
    }
}

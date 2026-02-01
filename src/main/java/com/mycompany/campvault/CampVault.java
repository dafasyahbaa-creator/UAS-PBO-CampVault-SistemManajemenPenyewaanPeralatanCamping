/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
import java.util.Scanner;

// ================= CLASS MAIN =================
public class CampVault {

    public static void main(String[] args) {

        // Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Object manajemen (aggregation ke Peralatan)
        ManajemenPeralatan manager = new ManajemenPeralatan();

        // File handling: load data
        manager.loadData();

        // Jika data kosong, isi data awal
        if (manager.isEmpty()) {
            manager.dataAwal();
            manager.saveData();
        }

        int pilihan;
        do {
            System.out.println("\n=================================");
            System.out.println("           CAMPVAULT");
            System.out.println(" Sistem Manajemen Penyewaan Peralatan Camping");
            System.out.println("=================================");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Status");
            System.out.println("5. Cek Status");
            System.out.println("6. Hitung Biaya Sewa");
            System.out.println("7. Keluar");
            System.out.print("Pilih Menu : ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1 -> manager.tambahData();
                case 2 -> manager.tampilData();
                case 3 -> manager.cariData();
                case 4 -> manager.ubahStatus();
                case 5 -> manager.cekStatus();
                case 6 -> manager.hitungBiayaSewa();
                case 7 -> {
                    manager.saveData();
                    System.out.println("Program selesai. Terima kasih!");
                }

                default -> System.out.println("Menu tidak valid!");
            }

        } while (pilihan != 7);
    }
}

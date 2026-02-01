/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campvault;

/**
 *
 * @author ThinkPad
 */
// Interface untuk standarisasi pengelolaan status barang
public interface StatusBarang {

    // Method untuk menampilkan status barang
    void cekStatus();

    // Method untuk mengubah status barang
    void ubahStatus(Status status);
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

/** Kontrak akses data peminjaman yang dibutuhkan PeminjamanService. */
public interface PeminjamanDao {
    Peminjaman tambah(Peminjaman peminjaman);
    Peminjaman cariId(int id);
    void ubah(Peminjaman peminjaman);
    int jumlahAktif(int anggotaId);
}
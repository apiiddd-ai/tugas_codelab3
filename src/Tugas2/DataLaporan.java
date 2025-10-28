package Tugas2;

import java.util.ArrayList;

/**
 * Kelas DataLaporan berfungsi untuk menyimpan dan menampilkan seluruh laporan.
 * Ditambahkan fitur pencarian laporan berdasarkan nama pelapor.
 */
public class DataLaporan {
    private ArrayList<Laporan> daftarLaporan = new ArrayList<>();

    /**
     * Menambahkan laporan baru ke daftar.
     * @param laporan objek Laporan yang akan ditambahkan
     */
    public void tambahLaporan(Laporan laporan) {
        daftarLaporan.add(laporan);
    }

    /**
     * Menampilkan semua laporan yang telah disimpan.
     */
    public void tampilkanSemuaLaporan() {
        if (daftarLaporan.isEmpty()) {
            System.out.println("Belum ada laporan yang tersimpan.");
        } else {
            for (Laporan l : daftarLaporan) {
                l.tampilkanLaporan();
            }
        }
    }

    /**
     * Mencari laporan berdasarkan nama pelapor.
     * @param namaPelapor nama pelapor yang ingin dicari
     */
    public void cariLaporan(String namaPelapor) {
        boolean ditemukan = false;
        for (Laporan laporan : daftarLaporan) {
            if (laporan.getNamaPelapor().equalsIgnoreCase(namaPelapor)) {
                laporan.tampilkanLaporan();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada laporan dari pelapor bernama: " + namaPelapor);
        }
    }
}

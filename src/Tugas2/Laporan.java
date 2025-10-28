package Tugas2;

import java.time.LocalDate;

/**
 * Kelas Laporan digunakan untuk menyimpan data laporan masyarakat.
 */
public class Laporan {
    private String namaPelapor;
    private String jenisLaporan;
    private String deskripsi;
    private LocalDate tanggal;

    /**
     * Konstruktor untuk membuat objek Laporan baru.
     * @param namaPelapor nama pelapor laporan
     * @param jenisLaporan jenis laporan (misal: kehilangan, kerusakan)
     * @param deskripsi isi laporan
     * @param tanggal tanggal laporan dibuat
     */
    public Laporan(String namaPelapor, String jenisLaporan, String deskripsi, LocalDate tanggal) {
        this.namaPelapor = namaPelapor;
        this.jenisLaporan = jenisLaporan;
        this.deskripsi = deskripsi;
        this.tanggal = tanggal;
    }

    public String getNamaPelapor() { return namaPelapor; }
    public String getJenisLaporan() { return jenisLaporan; }
    public String getDeskripsi() { return deskripsi; }
    public LocalDate getTanggal() { return tanggal; }

    /**
     * Menampilkan detail laporan ke konsol.
     */
    public void tampilkanLaporan() {
        System.out.println("Nama Pelapor: " + namaPelapor);
        System.out.println("Jenis Laporan: " + jenisLaporan);
        System.out.println("Deskripsi: " + deskripsi);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("-------------------------");
    }
}


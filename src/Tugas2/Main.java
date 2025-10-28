package Tugas2;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Kelas Main adalah titik masuk program laporan masyarakat.
 * Menyediakan fitur login, input laporan, menampilkan, dan mencari laporan.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataLaporan data = new DataLaporan();

        while (true) {
            System.out.println("\n=== SISTEM LAPORAN MASYARAKAT ===");
            System.out.println("1. Tambah Laporan");
            System.out.println("2. Tampilkan Semua Laporan");
            System.out.println("3. Cari Laporan Berdasarkan Nama");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama pelapor: ");
                    String nama = sc.nextLine();

                    System.out.print("Masukkan jenis laporan: ");
                    String jenis = sc.nextLine();

                    System.out.print("Masukkan deskripsi: ");
                    String deskripsi = sc.nextLine();

                    Laporan laporan = new Laporan(nama, jenis, deskripsi, LocalDate.now());
                    data.tambahLaporan(laporan);
                    System.out.println(" Laporan berhasil disimpan!");
                    break;

                case 2:
                    System.out.println("\n Daftar Semua Laporan:");
                    data.tampilkanSemuaLaporan();
                    break;

                case 3:
                    System.out.print("Masukkan nama pelapor yang ingin dicari: ");
                    String cariNama = sc.nextLine();
                    data.cariLaporan(cariNama);
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}

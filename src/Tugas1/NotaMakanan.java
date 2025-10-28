package Tugas1;

public class NotaMakanan {
    private String namaMakanan;
    private int jumlah;
    private double harga;

    public NotaMakanan(String namaMakanan, int jumlah, double harga) {
        this.namaMakanan = namaMakanan;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public double hitungTotal() {
        return jumlah * harga;
    }

    public void tampilNota() {
        System.out.println("===== NOTA PEMESANAN =====");
        System.out.println("Nama Makanan : " + namaMakanan);
        System.out.println("Jumlah       : " + jumlah);
        System.out.println("Harga Satuan : Rp" + harga);
        System.out.println("Total Bayar  : Rp" + hitungTotal());
    }

    public static void main(String[] args) {
        NotaMakanan nota = new NotaMakanan("Nasi Goreng Spesial", 5, 18000);
        nota.tampilNota();
    }
}

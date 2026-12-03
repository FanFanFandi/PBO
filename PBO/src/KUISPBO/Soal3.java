package PBO.src.KUISPBO;
import java.util.Scanner;

class Barang {
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;

    public Barang(String kodeBarang, String namaBarang, int harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;

        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }

        if (stok >= 0) {
            this.stok = stok;
        } else {
            this.stok = 0;
        }
    }

    public String getkodeBarang() {
        return kodeBarang;
    }

    public String getnamaBarang() {
        return namaBarang;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok = stok + jumlah;
            System.out.println("Stok Berhasil ditambahkan!");
        } else {
            System.out.println("Jumlah tidak valid!");
        }
    }

    public void jualBarang(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok = stok - jumlah;
        } else {
            System.out.println("Pembelian tidak valid");
        }
    }

    public int hitungTotal(int jumlah) {
        int subtotal = harga * jumlah;
        int diskon = 0;

        if (subtotal >= 500000) {
            diskon = subtotal * 10 / 100;
        }

        return subtotal - diskon;
    }
}

public class Soal3 {
    public static void main(String[]args) {
        
    }

    
}
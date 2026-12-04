
import java.util.Scanner;

// Pertemuan 5 & 6: Encapsulation
class Kamera {
    private String nama;
    private double harga;
    private boolean tersedia = true;

    public Kamera(String nama, double harga) {
        this.nama = nama;
        setHarga(harga);
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        }
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}

// Pertemuan 6: Encapsulation pada Data Penyewa
class Penyewa {
    private String nama;
    private String telepon;

    public Penyewa(String nama, String telepon) {
        this.nama = nama;
        this.telepon = telepon;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }
}

public class SewaKamera {

    // Pertemuan 4: Function dan Parameter
    static double hitungTotal(double harga, int hari) {
        return harga * hari;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Kamera k1 = new Kamera("Sony A7C II", 250000);
        Kamera k2 = new Kamera("Canon EOS R8", 200000);

        int menu;

        do {
            System.out.println("\n=== SEWA KAMERA ===");
            System.out.println("1. Daftar Kamera");
            System.out.println("2. Sewa Kamera");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\n=== DAFTAR KAMERA ===");

                    System.out.println("1. " + k1.getNama()
                            + " - Rp" + k1.getHarga()
                            + (k1.isTersedia() ? " (Tersedia)" : " (Disewa)"));

                    System.out.println("2. " + k2.getNama()
                            + " - Rp" + k2.getHarga()
                            + (k2.isTersedia() ? " (Tersedia)" : " (Disewa)"));
                    break;

                case 2:
                    System.out.println("\n=== PILIH KAMERA ===");
                    System.out.println("1. " + k1.getNama());
                    System.out.println("2. " + k2.getNama());
                    System.out.print("Pilih kamera: ");
                    int pilih = input.nextInt();

                    if (pilih != 1 && pilih != 2) {
                        System.out.println("Pilihan tidak valid.");
                        break;
                    }

                    Kamera k = (pilih == 1) ? k1 : k2;

                    if (!k.isTersedia()) {
                        System.out.println("Kamera sedang disewa.");
                        break;
                    }

                    input.nextLine();

                    System.out.print("Nama penyewa: ");
                    String nama = input.nextLine();

                    System.out.print("Nomor telepon: ");
                    String telp = input.nextLine();

                    // Membuat objek Penyewa
                    Penyewa p = new Penyewa(nama, telp);

                    System.out.print("Lama sewa (hari): ");
                    int hari = input.nextInt();

                    if (hari > 0) {
                        double total = hitungTotal(k.getHarga(), hari);
                        k.setTersedia(false);

                        System.out.println("\n=== DETAIL SEWA ===");
                        System.out.println("Nama: " + p.getNama());
                        System.out.println("Telepon: " + p.getTelepon());
                        System.out.println("Kamera: " + k.getNama());
                        System.out.println("Harga/hari: Rp" + k.getHarga());
                        System.out.println("Lama sewa: " + hari + " hari");
                        System.out.println("Total: Rp" + total);
                        System.out.println("Status: Kamera sedang disewa");
                    } else {
                        System.out.println("Lama sewa tidak valid.");
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (menu != 3);

        input.close();
    }
}

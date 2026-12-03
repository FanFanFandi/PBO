
import java.util.Scanner;

// Parent Class
class Kamera {
    private String nama;
    private double harga;
    private boolean tersedia = true;

    public Kamera(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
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

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}

// Child Class Sony
class Sony extends Kamera {
    private String stabilisasi;

    public Sony() {
        super("Sony A7C II", 250000);
        this.stabilisasi = "5-Axis Stabilization";
    }

    public String getStabilisasi() {
        return stabilisasi;
    }
}

// Child Class Canon
class Canon extends Kamera {
    private String autofocus;

    public Canon() {
        super("Canon EOS R8", 200000);
        this.autofocus = "Dual Pixel CMOS AF II";
    }

    public String getAutofocus() {
        return autofocus;
    }
}

// Class Penyewa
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

// Class Transaksi Sewa
class TransaksiSewa {
    private Kamera kamera;
    private Penyewa penyewa;
    private int hari;
    private double total;

    public TransaksiSewa(Kamera kamera, Penyewa penyewa, int hari) {
        this.kamera = kamera;
        this.penyewa = penyewa;
        this.hari = hari;
        this.total = kamera.getHarga() * hari;
    }

    public void tampilkanDetail() {
        System.out.println("\n=== DETAIL SEWA ===");
        System.out.println("Nama: " + penyewa.getNama());
        System.out.println("Telepon: " + penyewa.getTelepon());
        System.out.println("Kamera: " + kamera.getNama());
        System.out.println("Harga/hari: Rp" + kamera.getHarga());
        System.out.println("Lama sewa: " + hari + " hari");
        System.out.println("Total: Rp" + total);
    }

    public Kamera getKamera() {
        return kamera;
    }
}

public class SewaKamera {

    // Function dan Parameter
    static double hitungTotal(double harga, int hari) {
        return harga * hari;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Sony k1 = new Sony();
        Canon k2 = new Canon();

        TransaksiSewa transaksi = null;
        int menu;

        do {
            System.out.println("\n=== SEWA KAMERA ===");
            System.out.println("1. Daftar Kamera");
            System.out.println("2. Sewa Kamera");
            System.out.println("3. Kembalikan Kamera");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\n=== DAFTAR KAMERA ===");

                    System.out.println("1. " + k1.getNama());
                    System.out.println("   Harga: Rp" + k1.getHarga());
                    System.out.println("   Stabilisasi: " + k1.getStabilisasi());
                    System.out.println("   Status: " +
                            (k1.isTersedia() ? "Tersedia" : "Disewa"));

                    System.out.println("\n2. " + k2.getNama());
                    System.out.println("   Harga: Rp" + k2.getHarga());
                    System.out.println("   Autofocus: " + k2.getAutofocus());
                    System.out.println("   Status: " +
                            (k2.isTersedia() ? "Tersedia" : "Disewa"));
                    break;

                case 2:
                    if (transaksi != null) {
                        System.out.println("Selesaikan transaksi sebelumnya dahulu.");
                        break;
                    }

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

                    System.out.print("Lama sewa (hari): ");
                    int hari = input.nextInt();

                    if (hari > 0) {
                        Penyewa p = new Penyewa(nama, telp);

                        transaksi = new TransaksiSewa(k, p, hari);
                        k.setTersedia(false);

                        transaksi.tampilkanDetail();
                        System.out.println("Status: Kamera sedang disewa");
                    } else {
                        System.out.println("Lama sewa tidak valid.");
                    }
                    break;

                case 3:
                    if (transaksi == null) {
                        System.out.println("Tidak ada transaksi aktif.");
                    } else {
                        transaksi.getKamera().setTersedia(true);
                        transaksi = null;

                        System.out.println("Kamera berhasil dikembalikan.");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (menu != 4);

        input.close();
    }
}

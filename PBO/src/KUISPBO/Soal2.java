package PBO.src.KUISPBO;
import java.util.Scanner;

public class Soal2 {

    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Soal2(String nim, String nama, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(tugas);
        setNilaiUTS(uts);
        setNilaiUAS(uas);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }
    
    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiTugas = nilai;
        } else {
            System.out.println("Nilai Tugas Tidak Valid!");
        }
    }

    public void setNilaiUTS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUTS = nilai;
        } else {
            System.out.println("Nilai UTS Tidak Valid!");
        }
    }

    public void setNilaiUAS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUAS = nilai;
        } else {
            System.out.println("Nilai UAS Tidak Valid!");
        }
    }

    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");

        System.out.print("Masukan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukan Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukan Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukan Nilai UAS: ");
        double uas = input.nextDouble();

        Soal2 mhs = new Soal2 (nim, nama, tugas, uts, uas);

        System.out.println("\n=== HASIL PENILAIAN ===");
        System.out.println("NIM         : " + mhs.getNim());
        System.out.println("Nama        : " + mhs.getNama());
        System.out.println("Nilai Tugas : " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS   : " + mhs.getNilaiUTS());
        System.out.println("Nilai UAS   : " + mhs.getNilaiUAS());

        System.out.printf("%nNilai Akhir : %.2f%n", mhs.hitungNilaiAkhir());
        System.out.println("Status       : " + mhs.tentukanStatus());

        input.close();
    }
    
}

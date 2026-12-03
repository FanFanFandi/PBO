package PBO.src.KUISPBO;
import java.util.Scanner;

class Buku{
    String judul;
    String penulis;
    int TahunTerbit;

    public Buku (String judul, String penulis, int TahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.TahunTerbit = TahunTerbit;
    }

    void TampilkanInfo () {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Tahun Terbit   : " + TahunTerbit);
    }
}   

public class Soal1 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("INPUT BUKU PERTAMA");
        System.out.print("Judul         : ");
        String judul1 = input.nextLine();

        System.out.print("Penulis       : ");
        String penulis1 = input.nextLine();

        System.out.print("Tahun Terbit  : ");
        int Tahun1 = input.nextInt();
        input.nextLine();

        System.out.println("\nINPUT BUKU KEDUA");
        System.out.print("Judul         : ");
        String judul2 = input.nextLine();

        System.out.print("Penulis       : ");
        String penulis2 = input.nextLine();

        System.out.print("Tahun Terbit    : ");
        int Tahun2 = input.nextInt();

        Buku buku1 = new Buku (judul1, penulis1, Tahun1);
        Buku buku2 = new Buku (judul2, penulis2, Tahun2);

        buku1.TampilkanInfo();
        buku2.TampilkanInfo();

        input.close();
    }

}
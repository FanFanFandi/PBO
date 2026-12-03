import java.util.Scanner;

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner fanfan = new Scanner(System.in);

        System.out.print("Masukkan alas: ");
        double alas = fanfan.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double tinggi = fanfan.nextDouble();

        double luas = 0.5 * alas * tinggi;

        System.out.println("Luas segitiga = " + luas);

        fanfan.close();
    }
}
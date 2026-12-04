import java.util.Scanner;

public class Lingkaran {

    static double hitungLuas(double r) {
        return Math.PI * Math.pow(r, 2);
    }

    static double hitungKeliling(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double jariJari, luas, keliling;

        System.out.print("Masukkan jari-jari lingkaran: ");
        jariJari = input.nextDouble();

        luas = hitungLuas(jariJari);
        keliling = hitungKeliling(jariJari);

        System.out.println("Luas lingkaran     : " + luas);
        System.out.println("Keliling lingkaran : " + keliling);

        input.close();
    }
}
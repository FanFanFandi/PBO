import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner fanfan = new Scanner(System.in);

        System.out.print("Jari Jari Lingkaran: ");
        double r = fanfan.nextDouble();

        double phi;
        String rumusPhi;

        if (r % 7 == 0) {
            phi = 22.0 / 7.0;
            rumusPhi = "22/7";
        } else {
            phi = 3.14;
            rumusPhi = "3.14";
        }

        double Keliling = 2 * phi * r;

        System.out.println("Rumus: 2 x " + rumusPhi + " x " + r);
        System.out.println("Keliling = " + Keliling);

        fanfan.close();
    }
}
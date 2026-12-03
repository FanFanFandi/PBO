import java.util.Scanner;

public class BilanganTerbesar {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = input.nextInt();

        if (angka1 > angka2) {
            System.out.println("Bilangan terbesar: " + angka1);
        } else if (angka2 > angka1) {
            System.out.println("Bilangan terbesar: " + angka2);
        } else {
            System.out.println("Kedua bilangan sama besar.");
        }

        input.close();
    }
}

import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {
        Scanner fanfan = new Scanner(System.in);

        System.out.print("Masukkan Panjang: ");
        double Panjang = fanfan.nextDouble();

        System.out.print("Masukkan Lebar: ");
        double Lebar = fanfan.nextDouble();

        double luas = Panjang *Lebar;

        System.out.println("Luas Persegi Panjang = " + luas);

        fanfan.close();
    }
}
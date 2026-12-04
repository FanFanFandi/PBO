import java.util.Scanner;

public class Diskon {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total pembelian: Rp");
        double pembelian = input.nextDouble();

        double diskon;
        double total;

        if (pembelian >= 300000) {
            diskon = pembelian * 0.10;
            total = pembelian - diskon;
        } else {
            total = pembelian;
        }

        System.out.println("Total pembelian : Rp" + pembelian);
        System.out.println("Total pembayaran: Rp" + total);

        input.close();
    }
}

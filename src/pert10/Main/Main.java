package src.pert10.Main;

import java.util.Scanner;

import src.pert10.Hewan.Hewan;
import src.pert10.Hewan.Anak.Herbivora;
import src.pert10.Hewan.Anak.Karnivora;
import src.pert10.Hewan.Anak.Omnivora;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah hewan (minimal 2): ");
        int jumlah = input.nextInt();
        input.nextLine();

        while (jumlah < 2) {
            System.out.print("Minimal harus 2 hewan! Masukkan ulang: ");
            jumlah = input.nextInt();
            input.nextLine();
        }

        Hewan[] daftarHewan = new Hewan[jumlah];

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\n===== DATA HEWAN KE-" + (i + 1) + " =====");

            System.out.println("1. Herbivora");
            System.out.println("2. Karnivora");
            System.out.println("3. Omnivora");

            System.out.print("Pilih kelompok hewan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            while (pilihan < 1 || pilihan > 3) {
                System.out.print("Pilihan salah! Masukkan 1-3: ");
                pilihan = input.nextInt();
                input.nextLine();
            }

            System.out.print("Nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Umur: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Jenis hewan: ");
            String jenis = input.nextLine();

            System.out.print("Habitat: ");
            String habitat = input.nextLine();

            System.out.print("Keunikan: ");
            String keunikan = input.nextLine();

            switch (pilihan) {

                case 1:
                    daftarHewan[i] = new Herbivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;

                case 2:
                    daftarHewan[i] = new Karnivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;

                case 3:
                    daftarHewan[i] = new Omnivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;
            }
        }

        System.out.println("\n\n===== DAFTAR SELURUH HEWAN =====");

        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\n----------------------------");
            System.out.println("DATA HEWAN KE-" + (i + 1));
            System.out.println("----------------------------");

            daftarHewan[i].tampilkanInfo();
        }

        input.close();
    }
}

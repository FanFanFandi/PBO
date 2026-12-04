package src.pert10.Hewan.Anak;

import src.pert10.Hewan.Hewan;

public class Herbivora extends Hewan {

    public Herbivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public String jenisMakanan() {
        return "Tumbuhan";
    }

    @Override
    protected void tampilkanCiriKelompok() {
        System.out.println("Kelompok   : Herbivora");
        System.out.println("Karakter   : Memakan tumbuhan");
    }
}

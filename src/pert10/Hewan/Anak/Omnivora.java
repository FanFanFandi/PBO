package src.pert10.Hewan.Anak;

import src.pert10.Hewan.Hewan;

public class Omnivora extends Hewan {

    public Omnivora(String nama, int umur, String jenis,
                    String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public String jenisMakanan() {
        return "Tumbuhan dan Daging";
    }

    @Override
    protected void tampilkanCiriKelompok() {
        System.out.println("Kelompok   : Omnivora");
        System.out.println("Karakter   : Memakan tumbuhan dan daging");
    }
}

package src.pert10.Hewan.Anak;

import src.pert10.Hewan.Hewan;

public class Karnivora extends Hewan {

    public Karnivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public String jenisMakanan() {
        return "Daging";
    }

    @Override
    protected void tampilkanCiriKelompok() {
        System.out.println("Kelompok   : Karnivora");
        System.out.println("Karakter   : Memakan daging");
    }
}

package src.pert10.Hewan;

public abstract class Hewan {

    public String kingdom = "Animalia";

    private String nama;
    private int umur;
    private String jenis;
    private String keunikan;

    protected String habitat;

    public Hewan(String nama, int umur, String jenis,
                 String habitat, String keunikan) {

        setNama(nama);
        setUmur(umur);
        setJenis(jenis);
        setKeunikan(keunikan);
        this.habitat = habitat;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getJenis() {
        return jenis;
    }

    public String getKeunikan() {
        return keunikan;
    }

    public void setNama(String nama) {
        if (validasiNama(nama)) {
            this.nama = nama;
        } else {
            this.nama = "Tidak diketahui";
        }
    }

    public void setUmur(int umur) {
        if (umur >= 0) {
            this.umur = umur;
        } else {
            this.umur = 0;
        }
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public void setKeunikan(String keunikan) {
        this.keunikan = keunikan;
    }

    private boolean validasiNama(String nama) {
        return nama != null && !nama.trim().isEmpty();
    }

    public abstract String jenisMakanan();

    protected abstract void tampilkanCiriKelompok();

    public void tampilkanInfo() {

        System.out.println("Nama       : " + getNama());
        System.out.println("Umur       : " + getUmur() + " tahun");
        System.out.println("Jenis      : " + getJenis());
        System.out.println("Habitat    : " + habitat);
        System.out.println("Keunikan   : " + getKeunikan());
        System.out.println("Kingdom    : " + kingdom);
        System.out.println("Makanan    : " + jenisMakanan());

        tampilkanCiriKelompok();
    }
}

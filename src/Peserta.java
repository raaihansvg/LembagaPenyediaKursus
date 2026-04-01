import java.util.ArrayList;

abstract class Peserta {
    /* ATRIBUT */
    protected String noKtp;
    protected String nama;
    protected String email;
    protected ArrayList<Registrasi> daftarRegistrasi;
    
    /* KONSTRUKTOR DEFAULT */
    public Peserta(){
        noKtp = "";
        nama = "";
        email = "";
        daftarRegistrasi = new ArrayList<>();
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public Peserta(String noKtp, String nama, String email){
        this.noKtp = noKtp;
        this.nama = nama;
        this.email = email;
        daftarRegistrasi  = new ArrayList<>();
    }

    /* METHOD */
    /* GETTER */
    public String getNoKtp(){
        return noKtp;
    }
    public String getNama(){
        return nama;
    }
    public String getEmail(){
        return email;
    }
    public ArrayList<Registrasi> getRegistrasi(){
        return daftarRegistrasi;
    }
    /* SETTER */
    public void setNoKtp(String noKtp){
        this.noKtp = noKtp;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public void setEmail(String email){
        this.email = email;
    }
    /* METHOD ABSTRACT */
    public abstract double getDiskon();
    public abstract String getTipe();

    /* METHOD TAMBAHAN */
    public boolean tambahRegistrasi(Registrasi registrasi){
        if (daftarRegistrasi.size() >= 3){
            System.out.println("Gagal: Peserta sudah mendaftar 3 pelatihan (maksimal)");
            return false;
        }
        daftarRegistrasi.add(registrasi);
        return true;
    }
    /* OUTPUT */
    public void tampilDetail() {
    System.out.println("=== Detail Peserta ===");
    System.out.println("No KTP  : " + noKtp);
    System.out.println("Nama    : " + nama);
    System.out.println("Email   : " + email);
    System.out.println("Tipe    : " + getTipe());

    System.out.println("\n--- Daftar Pelatihan yang Diikuti ---");
    if (daftarRegistrasi.isEmpty()) {
        System.out.println("Belum ada pelatihan yang didaftar.");
    } else {
        for (int i = 0; i < daftarRegistrasi.size(); i++) {
            System.out.println("\n[Pelatihan " + (i + 1) + "]");
            daftarRegistrasi.get(i).tampilDetail(this);
        }
    }
}

}

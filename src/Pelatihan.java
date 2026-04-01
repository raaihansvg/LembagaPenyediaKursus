abstract class Pelatihan {
    /* ATRIBUT */
    protected String kode;
    protected String nama;
    protected int kouta;
    protected String namaInfastruktur;
    protected double harga;
    protected static double pajak;

    /* KONSTRUKTOR DEFAULT */
    public Pelatihan(){
        kode = "";
        nama = "";
        kouta = 0;
        namaInfastruktur = "";
        harga = 0.0;
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public Pelatihan(String kode, String nama, int kouta, String namaInfastruktur,double harga){
        this.kode = kode;
        this.nama = nama;
        this.kouta = kouta;
        this.namaInfastruktur = namaInfastruktur;
        this.harga = harga;
    }
    /* METHOD */
    /* STATIC */
    public static void setPajak(double pajak){
        Pelatihan.pajak = pajak;
    }
    public static double getPajak(){
        return pajak;
    }
    /* GETTER */
    public String getKode(){
        return kode;
    }
    public String getNama(){
        return nama;
    }
    public int getKouta(){
        return kouta;
    }
    public String getNamaInfastruktur(){
        return namaInfastruktur;
    }
    public double getHarga(){
        return harga;
    }
    /* SETTER */
    public void setKode(String kode){
        this.kode = kode;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public void setKouta(int kouta){
        this.kouta = kouta;
    }
    public void setNamaInfastruktur(String namaInfastruktur){
        this.namaInfastruktur = namaInfastruktur;
    }
    public void setHarga(double harga){
        this.harga = harga;
    }
    /* METHOD ABSTRACT */
    public abstract String getJenis();
    public abstract String getInfoTambahan();

    /* METHOD TAMBAHAN */
    public double getHargaSetelahPajak(){
        return harga + (pajak / 100.0 * harga);
    }

    /* OUUTPUT */
    public void tampilDetail(){
        System.out.println("=== DETAIL PELATIHAN ===");
        System.out.println("Kode: " + kode);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + getJenis());
        System.out.println("Kouta: " + kouta);
        System.out.println("Infastruktur: " + namaInfastruktur);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Pajak: " + pajak + "%");
        System.out.println("Harga Setelah Pajak: Rp " + getHargaSetelahPajak());
        System.out.println("Informasi tambahan: " + getInfoTambahan());
    }
}

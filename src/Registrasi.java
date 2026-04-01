public class Registrasi {
    /* ATRIBUT */
    private Pelatihan pelatihan;
    private String tanggalRegistrasi;
    private String tanggalBayar;
    private String metodePembayaran;

    /* KONSTRUKTOR DEFAULT */
    public Registrasi(){
        pelatihan = null;
        tanggalRegistrasi = "";
        tanggalBayar = "";
        metodePembayaran = "";
    }
    /* KONSTRUKTOR DENGAN INPUT PARAMETER */
    public Registrasi(Pelatihan pelatihan, String tanggalRegistrasi, String tanggalBayar,String metodePembayaran){
        this.pelatihan = pelatihan;
        this.tanggalRegistrasi = tanggalRegistrasi;
        this.tanggalBayar = tanggalBayar;
        this.metodePembayaran = metodePembayaran;
    }

    /* METHOD */
    /* SETTER */
    public void setPelatihan(Pelatihan pelatihan){
        this.pelatihan = pelatihan;
    }
    public void setTanggalRegistrasi(String tanggalRegistrasi){
        this.tanggalRegistrasi = tanggalRegistrasi;
    }
    public void setTanggalBayar(String tanggalBayar){
        this.tanggalBayar = tanggalBayar;
    }
    public void setMetodePembayaran(String metodePembayaran){
        this.metodePembayaran = metodePembayaran;
    }
    /* GETTER */
    public Pelatihan getPelatihan(){
        return pelatihan;
    }
    public String getTanggalRegistrasi(){
        return tanggalRegistrasi;
    }
    public String getTanggalBayar(){
        return tanggalBayar;
    }
    public String getMetodePembayaran(){
        return metodePembayaran;
    }
    /* METHOD TAMBAHAN */
    public double HitungHargaAkhir(Peserta peserta){
        double harga = pelatihan.getHarga();
        double diskon = peserta.getDiskon();
        double pajak = Pelatihan.getPajak();
        double potonganDiskon = (diskon / 100.0) * harga;
        double tambahpajak = (pajak / 100.0) * harga;

        return harga - potonganDiskon + tambahpajak;
    }

    public void tampilDetail(Peserta peserta){
        double harga = pelatihan.getHarga();
        double diskon = peserta.getDiskon();
        double pajak = Pelatihan.getPajak();
        double hargaAkhir = HitungHargaAkhir(peserta);

        
        System.out.println("Pelatihan          : " + pelatihan.getNama() + " (" + pelatihan.getKode() + ")");
        System.out.println("Jenis              : " + pelatihan.getJenis());
        System.out.println("Harga Awal         : Rp " + harga);
        System.out.println("Diskon             : " + diskon + "% (Rp " + (diskon / 100.0 * harga) + ")");
        System.out.println("Pajak              : " + pajak + "% (Rp " + (pajak / 100.0 * harga) + ")");
        System.out.printf("Harga Akhir        : Rp %.2f%n", hargaAkhir);
        System.out.println("Tgl Registrasi     : " + tanggalRegistrasi);
        System.out.println("Tgl Bayar          : " + tanggalBayar);
        System.out.println("Metode Pembayaran  : " + metodePembayaran);
    }
}
    

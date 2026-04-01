public class PesertaMember extends Peserta{
    /* ATRIBUT */
    private String noAnggota;
    private String tanggalMulai;
    private static double diskon;

    /* KONSTRUKTOR DEFAULT */
    public PesertaMember(){
        super();
        noAnggota = "";
        tanggalMulai = "";
        diskon = 0.0;
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public PesertaMember(String noKtp,String nama, String email,String noAnggota,String tanggalMulai){
        super(noKtp,nama,email);
        this.noAnggota = noAnggota;
        this.tanggalMulai = tanggalMulai;
    }

    /* METHOD */
    /* SETTER */
    public void setNoAnggota(String noAnggota){
        this.noAnggota = noAnggota;
    }
    public void setTanggalMulai(String tanggalMulai){
        this.tanggalMulai = tanggalMulai;
    }
    public static void setDiskon(double diskon){
        PesertaMember.diskon = diskon;
    }
    /* GETTER */
    public String getNoAnggota(){
        return noAnggota;
    }
    public String getTanggalMulai(){
        return tanggalMulai;
    }
    public static double getDiskonStatic() {
        return diskon;
    }
    /* METHOD ABSTRACT */
    @Override
    public double getDiskon(){
        return diskon;
    }
    @Override
    public String getTipe(){
        return "Member";
    }  
}

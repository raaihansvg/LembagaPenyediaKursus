public class PelatihanInsidential extends Pelatihan{
    /* ATRIBUT */
    private String tanggal;
    private String modePelaksanaan;

    /* KONSTRUKTOR DEFAULT */
    public PelatihanInsidential(){
        super();
        tanggal = "";
        modePelaksanaan = "";
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public PelatihanInsidential(String kode, String nama, int kouta, String namaInfastruktur,double harga,String tanggal, String modePelaksanaan){
        super(kode,nama,kouta,namaInfastruktur,harga);
        this.tanggal = tanggal;
        this.modePelaksanaan = modePelaksanaan;
    }

    /* METHOD */
    /* SETTER */
    public void setTanggal(String tanggal){
        this.tanggal = tanggal;
    }
    public void setModePelaksanaan(String modePelaksanaan){
        this.modePelaksanaan = modePelaksanaan;
    }
    /* GETTER */
    public String getTanggal(){
        return tanggal;
    }
    public String getModePelaksanaan(){
        return modePelaksanaan;
    }

    /* METHOD SUPER */
    @Override
    public String getJenis(){
        return "Insidential";
    }
    @Override
    public String getInfoTambahan(){
        return "Tanggal: " + tanggal + "\nModePelaksanaan: " + modePelaksanaan;
    }
    
}

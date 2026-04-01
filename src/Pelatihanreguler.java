public class Pelatihanreguler extends Pelatihan{
    /* ATRIBUT */
    private int durasi;
    private String level;
    private String metode;

    /* KONSTRUKTOR DEFAULT */
    public Pelatihanreguler(){
        super();
        durasi = 0;
        level = "";
        metode = "";
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public Pelatihanreguler(String kode, String nama, int kouta, String namaInfastruktur,double harga,int durasi,String level,String metode){
        super(kode,nama,kouta,namaInfastruktur,harga);
        this.durasi = durasi;
        this.level = level;
        this.metode = metode;
    }
    /* SETTER */
    public void setDurasi(int durasi){
        this.durasi = durasi;
    }
    public void setLevel(String level){
        this.level = level;
    }
    public void setMetode(String metode){
        this.metode = metode;
    }
    /* GETTER */
    public int getDurasi(){
        return durasi;
    }
    public String getLevel(){
        return level;
    }
    public String getMetode(){
        return metode;
    }
    /* METHOD SUPER */
    @Override 
    public String getJenis(){
        return "Reguler";
    }
    @Override
    public String getInfoTambahan(){
        return "Durasi: " + durasi + "\nLevel: " + level + "\nMetode: " + metode;
    }
}

public class PesertaUmum extends Peserta{
    /* ATRIBUT */
    /* TIDAK ADA */
    /* KONSTRUKTOR DEFAULT*/
    public PesertaUmum(){
        super();
    }
    /* KONSTRUKTOR INPUT PARAMETER */
    public PesertaUmum(String noKtp,String nama,String email){
        super(noKtp,nama,email);
    }

    @Override
    public  double getDiskon(){
        return 0;
    }
    @Override
    public  String getTipe(){
        return "Umum";
    }
    
}

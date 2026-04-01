public class Main {
    public static void main(String[] args) {

        // =============================================
        // SETUP PAJAK & DISKON MEMBER
        // =============================================
        Pelatihan.setPajak(10);          
        PesertaMember.setDiskon(15);     

        // =============================================
        // BUAT OBJEK PELATIHAN
        // =============================================
        PelatihanInsidential pi1 = new PelatihanInsidential(
            "INS001", "Workshop AI Terkini", 50, "Rina Dewi",
            200000, "2025-08-10", "online"
        );

        PelatihanInsidential pi2 = new PelatihanInsidential(
            "INS002", "Seminar Cybersecurity", 30, "Hendra Kusuma",
            150000, "2025-09-05", "offline"
        );

        Pelatihanreguler pr1 = new Pelatihanreguler(
            "REG001", "Java Programming", 20, "Budi Santoso",
            500000, 3, "basic", "kelompok"
        );

        Pelatihanreguler pr2 = new Pelatihanreguler(
            "REG002", "Python for Data Science", 15, "Agus Pratama",
            750000, 6, "intermediate", "privat"
        );

        // =============================================
        // TAMPIL DETAIL PELATIHAN
        // =============================================
        System.out.println("========================================");
        pi1.tampilDetail();
        System.out.println("========================================");
        pr1.tampilDetail();
        System.out.println("========================================");

        // =============================================
        // BUAT OBJEK PESERTA
        // =============================================
        PesertaUmum pu1 = new PesertaUmum("3301010101010001", "Siti Aminah", "siti@email.com");

        PesertaMember pm1 = new PesertaMember(
            "3301010101010002", "Andi Wijaya", "andi@email.com",
            "MBR-001", "2024-01-15"
        );

        PesertaMember pm2 = new PesertaMember(
            "3301010101010003", "Dewi Lestari", "dewi@email.com",
            "MBR-002", "2024-03-20"
        );

        // =============================================
        // BUAT OBJEK REGISTRASI
        // =============================================
        Registrasi reg1 = new Registrasi(pr1, "2025-07-01", "2025-07-01", "tunai");
        Registrasi reg2 = new Registrasi(pi1, "2025-07-05", "2025-07-06", "non-tunai");
        Registrasi reg3 = new Registrasi(pr2, "2025-07-10", "2025-07-10", "tunai");
        Registrasi reg4 = new Registrasi(pi2, "2025-07-12", "2025-07-12", "non-tunai");

        // =============================================
        // DAFTARKAN REGISTRASI KE PESERTA
        // =============================================

        pu1.tambahRegistrasi(reg1);
        pu1.tambahRegistrasi(reg2);

       
        pm1.tambahRegistrasi(reg1);
        pm1.tambahRegistrasi(reg2);
        pm1.tambahRegistrasi(reg3);

    
        pm1.tambahRegistrasi(reg4);

        pm2.tambahRegistrasi(reg4);

        // =============================================
        // TAMPIL DETAIL PESERTA
        // =============================================
        System.out.println("========================================");
        pu1.tampilDetail();
        System.out.println("========================================");
        pm1.tampilDetail();
        System.out.println("========================================");
        pm2.tampilDetail();
        System.out.println("========================================");
    }
}
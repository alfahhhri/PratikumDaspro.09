public class PengunjungCafe09 {
    static void daftarPengunjung (String... namaPengunjung) {
        System.out.println("Daftar Nama pengunjung : ");
        for (String nama : namaPengunjung) {
         System.out.println("- " + nama);
        }     
        }
    
    public static void main(String[] args) {
       String [] tamu ={"Ali","Budi","Citra"};
       daftarPengunjung(tamu);
    }    
}
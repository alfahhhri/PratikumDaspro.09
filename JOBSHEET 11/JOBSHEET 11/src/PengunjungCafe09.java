public class PengunjungCafe09 {
    static void daftarPengunjung (String... namaPengunjung) {
        System.out.println("Daftar Nama pengunjung : ");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " +namaPengunjung[i]);     
        }
    }
    public static void main(String[] args) {
        daftarPengunjung("Ali","Budi","Citra");
    }    
}

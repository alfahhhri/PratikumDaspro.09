import java.util.Scanner;
public class NilaiMhs09 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        double [] nilai=new double[5];
        double kuis=0;
        double uts=0;
        double uas=0;
        String tambah="";
        int jmlMhs=0;
        int jmlLulus=0;
        int jmlTdkLulus=0;
       
        do { 
            System.out.print("Masukkan nama mahasiswa : ");
            String nama=sc.nextLine();
            
        do { 
            System.out.print("Masukkan nilai kuis : ");
            kuis=sc.nextDouble();
            if (kuis <0 || kuis >100) {
                System.out.println("Nilai tidak valid. Ulangi!");
            } 
        } while (kuis <0 || kuis >100);
         do { 
            System.out.print("Masukkan nilai UTS : ");
            uts=sc.nextDouble();
            if (uts <0 || uts >100) {
                System.out.println("Nilai tidak valid. Ulangi!");
            } 
        } while (uts <0 || uts >100);
         do { 
            System.out.print("Masukkan nilai UAS : ");
            uas=sc.nextDouble();
            if (uas <0 || uas >100) {
                System.out.println("Nilai tidak valid. Ulangi!");
            } 
        } while (uas <0 || uas >100);
        double totalTugas=0;
        for (int i = 0; i <5; i++) {
            System.out.print("Masukkan nilai tugas ke- "+(i+1)+" : ");
            nilai[i]=sc.nextDouble();
            if (nilai[i]<0 || nilai[i] >100) {
            System.out.println("Nilai tidak valid. Ulangi!");
            sc.nextLine();
            i--;
            continue;
        } 
        totalTugas=totalTugas+nilai[i];
        }
        double rataTugas=totalTugas/5;

        double na=hitungAkhir(kuis, uts, uas, rataTugas);
        String status=tentukanStatus(na);
        System.out.println("Nama : "+nama);
        System.out.println("Nilai akhir : "+na);
        System.out.println("Status : "+status);
        jmlMhs++;
        if (status.equalsIgnoreCase("LULUS")) {
            jmlLulus++;
        } else {
            jmlTdkLulus++;
        }
       System.out.print("Tambah mahasiswa? (y/t) : ");
       tambah=sc.next();
       sc.nextLine();
    }   while (tambah.equalsIgnoreCase("y"));
    System.out.println("Jumlah mahasiswa : "+jmlMhs);
    System.out.println("Jumlah mahasiswa lulus : "+jmlLulus);
    System.out.println("Jumlah mahasiswa tidak lulus : "+jmlTdkLulus);
        
   
}
    static double hitungAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35*kuis+0.15*uts+0.30*uas+0.20*rataTugas;

    }
    static String tentukanStatus(double na) {
        if (na>50 ) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    }


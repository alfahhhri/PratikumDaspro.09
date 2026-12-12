import java.util.Scanner;
public class Internet09 {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        int jumlahGagal=0;
        double [] HasilUji=new double[5];
        double total=0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke- "+(i+1)+": ");
            HasilUji[i]=sc.nextDouble();
            if (HasilUji[i]==0) {
                jumlahGagal++;
            }
        }
        System.out.println("Jumlah gagal : "+jumlahGagal);
        System.out.println("Rata-rata kecepatan : "+hitungRataRata(HasilUji, jumlahGagal));
        System.out.println("Status : "+tentukanStatus(hitungRataRata(HasilUji, jumlahGagal)));

    }
    static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total=0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total +=nilai;
        }
        if (jumlahBerhasil==0) {
            return 0;
        }
        return total/jumlahBerhasil;

    }
    static String tentukanStatus(double hitungRataRata) {
        if (hitungRataRata>=20) {
            return "LAYAK";
        } else {
           return "TIDAK LAYAK";
        }
    }
}

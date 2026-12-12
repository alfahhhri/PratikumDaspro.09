
import java.util.Scanner;

public class Pegawai09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai : ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlah];
        int[][] jamKerja = new int[jumlah][5];
        int[] jmlHari = new int[5];

        for (int i = 0; i < jumlah; i++) {

            int totaljamkerja = 0;

            System.out.print("Masukkan nama pegawai ke-" + (i+1) + " : ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {

                System.out.print("Jam kerja hari ke-" + (j+1) + " : ");
                jamKerja[i][j] = sc.nextInt();

                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam kerja tidak valid. Ulangi input!");
                    System.out.print("Jam kerja hari ke-" + (j+1) + " : ");
                    jamKerja[i][j] = sc.nextInt();
                }

                totaljamkerja += jamKerja[i][j];
                jmlHari[j] += jamKerja[i][j];
            }

            sc.nextLine();

            int terbanyak = jamTerbanyak(jamKerja[i]);
            String pesan = statusLembur(totaljamkerja);

            System.out.println("\nNama : " + namaPegawai[i]);

            for (int j = 0; j < 5; j++) {
                System.out.println("Hari ke-" + (j+1) + " : " + jamKerja[i][j] + " jam");
            }

            System.out.println("Jam terbanyak : " + terbanyak);
            System.out.println("Total jam kerja : " + totaljamkerja);
            System.out.println("Status : " + pesan);
        }

        System.out.println("\n=== TOTAL JAM KERJA HARIAN ===");

        int tertinggi = jmlHari[0];

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j+1) + " : " + jmlHari[j] + " jam");

            if (jmlHari[j] > tertinggi) {
                tertinggi = jmlHari[j];
            }
        }

        System.out.println("\nHari dengan total jam tertinggi:");

        for (int j = 0; j < 5; j++) {
            if (jmlHari[j] == tertinggi) {
                System.out.println("Hari ke-" + (j+1));
            }
        }

        System.out.println("Total : " + tertinggi + " jam");

        sc.close();
    }

    static int jamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < 5; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }
    static String statusLembur(int totaljamkerja) {
        if (totaljamkerja > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}

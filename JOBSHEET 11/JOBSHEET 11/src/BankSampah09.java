import java.util.Scanner;
public class BankSampah09 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Setoran nasabah " + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idx = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        System.out.print("Jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\nData setoran:");
        tampilSetoran(setoran);

        System.out.println("\nSaldo nasabah (Rp3.000/kg):");
        for (int i = 0; i < n; i++) {
            System.out.println("Nasabah " + (i + 1) + " : Rp" + hitungSaldo(setoran[i], 3000));
        }

        System.out.println("Total setoran : " + totalSetoran(setoran) + " kg");

        int idx = nasabahTerbanyak(setoran);
        System.out.println("Setoran terbanyak: nasabah " + (idx + 1)
                + " (" + setoran[idx] + " kg)");
    }
}
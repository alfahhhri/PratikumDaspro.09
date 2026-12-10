import java.util.Scanner;
public class HitungBalok09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Input panjang: ");
        p = input.nextInt();

        System.out.print("Input lebar : ");
        l = input.nextInt();

        System.out.print("Input tinggi : ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang : " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok : " + vol);

    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
}
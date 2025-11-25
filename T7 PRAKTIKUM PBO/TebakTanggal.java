package T7;

import java.util.Scanner;

public class TebakTanggal {
     // method parameter
    public static int encodeTanggal(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nomor bulan (1-12): ");
        int bulan = sc.nextInt();
        System.out.print("Masukkan tanggal (1-31): ");
        int tanggal = sc.nextInt();

        int hasil = encodeTanggal(bulan, tanggal);
        System.out.println("Hasil encoding: " + hasil); // contoh: 1 & 14 -> 114
        sc.close();
    }
}

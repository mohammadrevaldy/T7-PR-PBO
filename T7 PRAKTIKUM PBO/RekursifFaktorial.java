package T7;

import java.util.Scanner;

public class RekursifFaktorial {
     public static long faktorial(int n) {
        if (n <= 1) return 1; // base case
        return n * faktorial(n - 1); // rekursif
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan n (non-negatif <=20): ");
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Masukan tidak valid (0-20).");
        } else {
            System.out.println(n + "! = " + faktorial(n));
        }
        sc.close();
    }
}

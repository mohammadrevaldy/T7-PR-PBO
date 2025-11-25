package T7;
import java.util.Scanner;

class MahasiswaSimple {
    private String nama;
    private String npm;
    private String kelas;

    MahasiswaSimple(String nama, String npm, String kelas) {
        this.nama = nama;   // this membedakan atribut dari parameter
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkan() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class InputMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        System.out.print("NPM: ");
        String npm = sc.nextLine();
        System.out.print("Kelas: ");
        String kelas = sc.nextLine();

        MahasiswaSimple m = new MahasiswaSimple(nama, npm, kelas);
        System.out.println("\nData Mahasiswa:");
        m.tampilkan();
        sc.close();
    }
}


package T7;
public class SumpahPemuda {
    public SumpahPemuda() {
        // konstruktor: menampilkan kalimat awal
        System.out.println("Kami putra dan putri Indonesia");
    }

    public void tampilkanTigaSumpah() {
        System.out.println("1. Bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda(); // konstruktor dipanggil
        sp.tampilkanTigaSumpah(); // method menampilkan lanjutan
    }
}

package T7;
public class Mobil {
    String merk;
    int tahun;

    Mobil(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    void info() {
        System.out.println("Merk: " + merk + ", Tahun: " + tahun);
    }
}


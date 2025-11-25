package T7;
import java.util.ArrayList;
import java.util.List;

class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void info() {
        System.out.println("Nama: " + nama + " | Status: " + status);
    }
}

class Dosen extends Civitas {
    String nidn;
    Dosen(String nama, String nidn) {
        super(nama, "Dosen");
        this.nidn = nidn;
    }
    @Override
    void info() {
        System.out.println("Nama: " + nama + " | Status: Dosen | NIDN: " + nidn);
    }
}

class Mahasiswa extends Civitas {
    String npm;
    Mahasiswa(String nama, String npm) {
        super(nama, "Mahasiswa");
        this.npm = npm;
    }
    @Override
    void info() {
        System.out.println("Nama: " + nama + " | Status: Mahasiswa | NPM: " + npm);
    }
}

class Staff extends Civitas {
    String idStaff;
    Staff(String nama, String idStaff) {
        super(nama, "Staff");
        this.idStaff = idStaff;
    }
    @Override
    void info() {
        System.out.println("Nama: " + nama + " | Status: Staff | ID: " + idStaff);
    }
}

public class CivitasTeknik {
    public static void main(String[] args) {
        List<Civitas> list = new ArrayList<>();
        list.add(new Dosen("Dr. Sari", "N12345"));
        list.add(new Mahasiswa("Andi", "2101234567"));
        list.add(new Staff("Budi", "S-001"));

        System.out.println("Daftar Civitas Fakultas Teknik:");
        for (Civitas c : list) {
            c.info(); // polymorphism: memanggil override yang sesuai
        }
    }
}

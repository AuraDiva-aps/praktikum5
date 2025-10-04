// MainAkademik.java
public class MainAkademik {
    public static void main(String[] args) {
        
        Mahasiswa mhs = new Mahasiswa("Rina", 20, "21001", "21001", "Teknik Informatika");
        Dosen dsn = new Dosen("Fachrul", 45, "9001", "9001", "PBO");

        // Polymorphism: overriding (method dari superclass dipanggil lewat subclass)
        Pengguna p1 = mhs;
        Pengguna p2 = dsn;

        p1.infoUmum();
        p1.tampilkanInfo();
        System.out.println();

        p2.infoUmum();
        p2.tampilkanInfo();
        System.out.println();

        // Interface: autentikasi
        mhs.autentikasi("21001", "mhs123"); // sukses
        mhs.autentikasi("21001", "salah");  // gagal
        dsn.autentikasi("9001", "dsn123");  // sukses
        dsn.autentikasi("9001", "salah");   // gagal
        System.out.println();

        // Overloading: inputData()
        mhs.inputData("Natasha Kay Lovi");
        mhs.inputData("Natasha Kay Lovi", 21);
        mhs.tampilkanInfo();
        System.out.println();

        // Overloading: bayarSpp()
        mhs.bayarSpp(500000);
        mhs.bayarSpp(500000, "Semester Genap");

        // Overloading: tambahNilai()
        dsn.tambahNilai("21001", 85.5);
        dsn.tambahNilai("21001", 85.5, "Tugas Akhir");
    }
}

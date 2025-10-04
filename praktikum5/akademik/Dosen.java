public class Dosen extends Pengguna implements Login {
    private String nidn;
    private String mataKuliah;

    public Dosen() {}

    public Dosen(String nama, int umur, String username, String nidn, String mataKuliah) {
        super(nama, umur, username);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    // Overriding abstract 
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Dosen ===");
        System.out.println("Nama    : " + nama);
        System.out.println("Umur    : " + umur);
        System.out.println("Username: " + username);
        System.out.println("NIDN    : " + nidn);
        System.out.println("Matakuliah: " + mataKuliah);
    }

    // Interface
    @Override
    public boolean autentikasi(String username, String password) {
        boolean ok = this.nidn != null && this.nidn.equals(username) && "dsn123".equals(password);
        System.out.println("Autentikasi Dosen (" + username + "): " + (ok ? "Sukses" : "Gagal"));
        return ok;
    }

    // Overloading
    public void tambahNilai(String nim, double nilai) {
        System.out.println("Memberi nilai " + nilai + " untuk NIM " + nim);
    }

    public void tambahNilai(String nim, double nilai, String keterangan) {
        System.out.println("Memberi nilai " + nilai + " untuk NIM " + nim + " (" + keterangan + ")");
    }
}

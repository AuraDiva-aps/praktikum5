public class Mahasiswa extends Pengguna implements Login {
    private String nim;
    private String jurusan;

    public Mahasiswa() {}

    public Mahasiswa(String nama, int umur, String username, String nim, String jurusan) {
        super(nama, umur, username);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    // Overriding abstract 
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Mahasiswa ===");
        System.out.println("Nama    : " + nama);
        System.out.println("Umur    : " + umur);
        System.out.println("Username: " + username);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }

    // Interface
    @Override
    public boolean autentikasi(String username, String password) {
        boolean ok = this.nim != null && this.nim.equals(username) && "mhs123".equals(password);
        System.out.println("Autentikasi Mahasiswa (" + username + "): " + (ok ? "Sukses" : "Gagal"));
        return ok;
    }

    // Overloading
    public void bayarSpp(double jumlah) {
        System.out.println(nama + " membayar SPP sebesar " + jumlah);
    }

    public void bayarSpp(double jumlah, String keterangan) {
        System.out.println(nama + " membayar SPP sebesar " + jumlah + " (" + keterangan + ")");
    }
}

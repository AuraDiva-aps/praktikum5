// Pengguna.java
public abstract class Pengguna {
    protected String nama;
    protected int umur;
    protected String username;

    public Pengguna() {}

    public Pengguna(String nama, int umur, String username) {
        this.nama = nama;
        this.umur = umur;
        this.username = username;
    }

    // Overloading 
    public void inputData(String nama) {
        this.nama = nama;
    }

    public void inputData(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Abstract method
    public abstract void tampilkanInfo();

    // Concrete method
    public void infoUmum() {
        System.out.println("Sistem Akademik - Data Pengguna");
    }
}

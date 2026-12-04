package model;

public class Kontak {
    private String nama;
    private String nomorHp;
    private String email;
    private String kategori;

    public Kontak(String nama, String nomorHp, String email, String kategori) {
        this.nama = nama;
        this.nomorHp = nomorHp;
        this.email = email;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public void setNomorHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String toCsvRow() {
        return String.join(",",
                escapeCsv(nama),
                escapeCsv(nomorHp),
                escapeCsv(email),
                escapeCsv(kategori));
    }

    private String escapeCsv(String value) {
        return value.replace(",", " ");
    }
}

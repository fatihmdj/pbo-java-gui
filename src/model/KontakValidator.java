package model;

public class KontakValidator {
    public static Kontak validasi(String nama, String nomorHp, String email, String kategori)
            throws IllegalArgumentException {
        String namaClean = nama.trim();
        String nomorHpClean = nomorHp.trim();
        String emailClean = email.trim();

        if (namaClean.isEmpty() || nomorHpClean.isEmpty() || emailClean.isEmpty()) {
            throw new IllegalArgumentException("Nama, Nomor HP, dan Email tidak boleh kosong");
        }
        if (!nomorHpClean.matches("\\d+")) {
            throw new IllegalArgumentException("Nomor HP harus berupa angka saja");
        }
        if (!emailClean.contains("@") || !emailClean.contains(".")) {
            throw new IllegalArgumentException("harus mengandung '@' dan '.'");
        }

        return new Kontak(namaClean, nomorHpClean, emailClean, kategori);
    }
}

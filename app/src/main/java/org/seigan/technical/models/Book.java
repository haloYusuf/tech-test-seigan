package org.seigan.technical.models;

public class Book {
    private final String kode;
    private final String judul;
    private final String pengarang;
    private final int tahun;
    private final double harga;

    public Book(String kode, String judul, String pengarang, int tahun, double harga) {
        this.kode = kode;
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.harga = harga;
    }

    public String getKode() {
        return this.kode;
    }

    public String getJudul() {
        return this.judul;
    }

    public String getPengarang() {
        return this.pengarang;
    }

    public int getTahun() {
        return this.tahun;
    }

    public double getHarga() {
        return this.harga;
    }

    @Override
    public String toString() {
        return this.kode + "|" + this.judul + "|" + this.pengarang + "|" + this.tahun + "|" + this.harga;
    }

    public String prettyOutput() {
        return "Kode : " + this.kode + " | " + "Judul : " + this.judul + " | " + "Pengarang : " + this.pengarang + " | "
                + "Tahun : " + this.tahun + " | " + "Harga : " + this.harga + "\n";
    }

}

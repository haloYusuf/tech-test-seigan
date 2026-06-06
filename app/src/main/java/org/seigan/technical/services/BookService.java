package org.seigan.technical.services;

import java.util.List;
import java.util.Scanner;

import org.seigan.technical.dao.book.BookDAO;
import org.seigan.technical.dao.book.BookDAOImpl;
import org.seigan.technical.models.Book;

public class BookService {
    BookDAO data;

    public BookService() {
        data = new BookDAOImpl();
    }

    private String defaultHeaderGetCode(Scanner scanner, String title, boolean isMenambah) {
        System.out.println("=== " + title + " ===");
        System.out.print("Kode : ");
        String kode = scanner.nextLine();

        while (isMenambah ? data.isAnyBook(kode) : !data.isAnyBook(kode)) {
            System.out.println("Kode sudah dipakai!");
            System.out.print("Kode : ");
            kode = scanner.nextLine();
        }
        return kode;
    }

    public void showListBook(Scanner scanner) {
        List<Book> dataBook = data.getAll();
        if (dataBook.isEmpty()) {
            System.out.println("Belum ada data yang tersedia!");
        } else {
            System.out.println("=== Menampilkan Daftar Buku ===");
            int hitung = 1;
            for (Book v : dataBook) {
                System.out.print(hitung + ". " + v.prettyOutput());
                hitung++;
            }
        }
    }

    public void showAddBook(Scanner scanner) {
        String kode = defaultHeaderGetCode(scanner, "Menambah Buku", true);

        System.out.print("Judul : ");
        String judul = scanner.nextLine();

        System.out.print("Pengarang : ");
        String pengarang = scanner.nextLine();

        System.out.print("Tahun : ");
        int tahun = scanner.nextInt();

        System.out.print("Harga : Rp.");
        double harga = scanner.nextDouble();

        if (data.add(new Book(kode, judul, pengarang, tahun, harga))) {
            System.out.println("Data buku berhasil ditambahkan!");
        } else {
            System.out.println("Gagal menambahkan data buku!");
        }
    }

    public void showUpdateBook(Scanner scanner) {
        String kode = defaultHeaderGetCode(scanner, "Mengubah Buku", false);

        Book bukuCurrent = data.getBookById(kode);

        System.out.print("Judul (" + bukuCurrent.getJudul() + "): ");
        String judul = scanner.nextLine();

        System.out.print("Pengarang (" + bukuCurrent.getPengarang() + "): ");
        String pengarang = scanner.nextLine();

        System.out.print("Tahun (" + bukuCurrent.getTahun() + "): ");
        int tahun = scanner.nextInt();

        System.out.print("Harga (Rp." + bukuCurrent.getHarga() + "): Rp.");
        double harga = scanner.nextDouble();

        if (data.update(bukuCurrent, new Book(kode, judul, pengarang, tahun, harga))) {
            System.out.println("Berhasil memperbarui buku " + bukuCurrent.getKode() + "!");
        } else {
            System.out.println("Gagal menghapus buku!");
        }
    }

    public void showDeleteBook(Scanner scanner) {
        String kode = defaultHeaderGetCode(scanner, "Menghapus Buku", false);

        Book bukuHapus = data.getBookById(kode);
        if (data.delete(bukuHapus)) {
            System.out.println("Berhasil menghapus buku " + bukuHapus.getJudul() + "!");
        } else {
            System.out.println("Gagal menghapus buku!");
        }
    }
}

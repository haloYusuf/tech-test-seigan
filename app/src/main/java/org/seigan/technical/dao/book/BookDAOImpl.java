package org.seigan.technical.dao.book;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.seigan.technical.models.Book;

public class BookDAOImpl implements BookDAO {

    private final File bookFile;
    private File tempFile;
    private List<Book> dataBook;

    BufferedReader reader;
    BufferedWriter writer;

    public BookDAOImpl() {
        bookFile = new File("dataBook.txt");
    }

    @Override
    public boolean isAnyBook(String id) {
        List<Book> data = this.getAll();
        for (Book v : data) {
            if (v.getKode().equals(id)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Book> getAll() {
        try (Scanner readData = new Scanner(bookFile)) {
            dataBook = new ArrayList<>();
            while (readData.hasNextLine()) {
                String dummy = readData.nextLine();
                if (!dummy.isEmpty()) {
                    String[] data = dummy.split("\\|");
                    dataBook.add(
                            new Book(data[0], data[1], data[2], Integer.parseInt(data[3]),
                                    Double.parseDouble(data[4])));
                }
            }
            return dataBook;
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        }

    }

    @Override
    public Book getBookById(String id) {
        List<Book> data = this.getAll();
        for (Book v : data) {
            if (v.getKode().equals(id)) {
                return v;
            }
        }
        return new Book("", "", "", 0, 0);
    }

    @Override
    public boolean add(Book book) {
        try (FileWriter myWriter = new FileWriter("dataBook.txt", true)) {

            myWriter.write(book.toString() + "\n");
            System.out.println("Successfully appended to the file.");
            return true;
        } catch (IOException e) {
            System.out.println("An error occurred.");
            return false;
        }
    }

    @Override
    public boolean update(Book tempBook, Book newBook) {
        try {

            modifyDataInit("updateBookTempt.txt");

            String lineToUpdate = tempBook.toString();
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.equals(lineToUpdate)) {
                    writer.write(newBook.toString() + System.getProperty("line.separator"));
                    continue;
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }
            writer.close();
            reader.close();
            return tempFile.renameTo(bookFile);
        } catch (IOException ex) {
            return false;
        }
    }

    @Override
    public boolean delete(Book book) {
        try {

            modifyDataInit("deletBookTemp.txt");

            String lineToRemove = book.toString();
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.equals(lineToRemove))
                    continue;
                writer.write(currentLine + System.getProperty("line.separator"));
            }
            writer.close();
            reader.close();
            return tempFile.renameTo(bookFile);
        } catch (IOException ex) {
            return false;
        }

    }

    private void modifyDataInit(String filename) throws IOException {
        tempFile = new File(filename);
        reader = new BufferedReader(new FileReader(bookFile));
        writer = new BufferedWriter(new FileWriter(tempFile));
    }

}

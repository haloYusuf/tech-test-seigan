package org.seigan.technical.dao.book;

import java.util.List;

import org.seigan.technical.models.Book;

public interface BookDAO {
    List<Book> getAll();

    boolean add(Book book);

    boolean isAnyBook(String id);

    Book getBookById(String id);

    boolean update(Book tempBook, Book newbook);

    boolean delete(Book book);

}

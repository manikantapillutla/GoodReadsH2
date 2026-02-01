package com.example.GoodH2Reads.repository;


import com.example.GoodH2Reads.model.Book;

import java.util.ArrayList;

public interface BookRepository {
    ArrayList<Book> getBooks();
    Book getBookById(int bookId);
    Book addBook(Book book);
    Book updateBook(int bookId, Book book);
    void deleteBook(int bookId);
}

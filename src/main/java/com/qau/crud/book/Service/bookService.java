package com.qau.crud.book.Service;

import com.qau.crud.book.pojo.Book;

import java.util.List;

public interface bookService {
    public void insert(Book book);

    void delete(int id);

    void update(Book book);

    List<Book> select();
}

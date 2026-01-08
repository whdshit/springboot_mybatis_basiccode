package com.qau.crud.book.Mapper;

import com.qau.crud.book.pojo.Book;

import java.util.List;

public interface bookMapper {
    void insert(Book book);

    void delete(int id);

    void update(Book book);

    List<Book> select();
}

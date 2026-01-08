package com.qau.crud.book.Service.impl;

import com.qau.crud.book.Mapper.bookMapper;
import com.qau.crud.book.Service.bookService;
import com.qau.crud.book.pojo.Book;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class bookImpl implements bookService {
    @Resource
    private bookMapper bookMapper;

    @Override
    public void insert(Book book) {
        bookMapper.insert(book);
    }

    @Override
    public void delete(int id) {
        bookMapper.delete(id);
    }

    @Override
    public void update(Book book) {
        bookMapper.update(book);
    }

    @Override
    public List<Book> select() {
        return bookMapper.select();
    }
}

package com.qau.crud.book.Controller;

import com.qau.crud.book.Service.bookService;
import com.qau.crud.book.pojo.Book;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/book")
public class bookController {
    @Resource
    private bookService bookService;

    @RequestMapping("/insert")
    public String insert(Book book) {
        bookService.insert(book);
        return "success";
    }

    @RequestMapping("/delete")
    public String delete(int id) {
        bookService.delete(id);
        return "success";
    }

    @RequestMapping("/update")
    public String update(Book book) {
        bookService.update(book);
        return "success";
    }

    @RequestMapping("/select")
    public List<Book> select() {
        return bookService.select();
    }

}

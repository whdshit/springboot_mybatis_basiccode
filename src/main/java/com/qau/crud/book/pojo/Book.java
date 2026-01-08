package com.qau.crud.book.pojo;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Book {
    private Integer id;
    private String bookname;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date bookstart;
    private String booktype;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public Date getBookstart() {
        return bookstart;
    }

    public void setBookstart(Date bookstart) {
        this.bookstart = bookstart;
    }

    public String getBooktype() {
        return booktype;
    }

    public void setBooktype(String booktype) {
        this.booktype = booktype;
    }
}

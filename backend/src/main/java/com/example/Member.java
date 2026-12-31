package com.example;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String name;
    private final List<Book> books = new ArrayList<>();

    public Member(String name) {
        this.name = name;
    }

    public void borrow(Book book) {
        // TODO: refuse a fourth book, otherwise add 
        if (books.size() >=3) {
            throw new IllegalStateException("Borrowing limit reached");
        } 
        books.add(book);
    }
}
package org.example;

import java.util.List;

public class Student {
    private String name;
    private List<Book> books;

    public Student ( String name, List<Book> books) {
        this.books = books;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Student: " + name;
    }
}

package com.siddhu.librarymvc.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.siddhu.librarymvc.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // count books
    @GetMapping("/count")
    public int countBooks() {
        return 150;
    }

    // price of book
    @GetMapping("/price")
    public double bookPrice() {
        return 499.50;
    }

    // list of books
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> books = new ArrayList<>();
        books.add("Java Programming");
        books.add("Spring Boot Guide");
        books.add("Python Basics");
        return books;
    }

    // book by id
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book details for ID: " + id;
    }

    // search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // author
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by author: " + name;
    }

    // add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // view books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
package com.example.library.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.library.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome API
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library System";
    }

    // 2 Count API
    @GetMapping("/count")
    public int countBooks() {
        return 10;
    }

    // 3 Price API
    @GetMapping("/price")
    public double bookPrice() {
        return 499.99;
    }

    // 4 List of books
    @GetMapping("/books")
    public List<String> books() {

        List<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("Spring Boot");
        list.add("React");
        list.add("Data Structures");

        return list;
    }

    // 5 Book details using PathVariable
    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable int id) {

        return "Book details for ID: " + id;
    }

    // 6 Search using RequestParam
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {

        return "Searching book: " + title;
    }

    // 7 Author name using PathVariable
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {

        return "Books written by: " + name;
    }

    // 8 Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);
        return "Book added successfully";
    }

    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {

        return bookList;
    }

}
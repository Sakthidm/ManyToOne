package com.example.ManytoOne.Controller;


import com.example.ManytoOne.Entity.Book;
import com.example.ManytoOne.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    public Book saveBook(@RequestBody Book book)
    {
        return bookService.saveBook(book);
    }

    @GetMapping("/all")
    public List<Book> getAllBooks()
    {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id)
    {
        return bookService.getBookById(id).orElseThrow(()-> new RuntimeException("Book not found"));
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book)
    {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id)
    {
        bookService.deleteBook(id);
        return "Book deleted with ID"+id;
    }

}

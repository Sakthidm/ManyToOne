package com.example.ManytoOne.Controller;

import com.example.ManytoOne.Entity.Author;
import com.example.ManytoOne.Service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping("/save")
    public Author saveAuthor (@RequestBody Author author)
    {
        if(author.getBooks() != null)
        {
            author.getBooks().forEach(book->book.setAuthor(author));
        }

        return authorService.saveAuthor(author);

    }

    @GetMapping("/all")
    public List<Author> getAllAuthors()
    {
        return authorService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable Long id)
    {
        return authorService.getAuthorById(id).orElseThrow(()-> new RuntimeException("Author not found"));
    }

    @PutMapping("/{id}")
    public Author updateAuthor(@PathVariable Long id, Author author)
    {
        return authorService.updateAuthor(id, author);
    }

    @DeleteMapping("/{id}")
    public String deleteAuthor(@PathVariable Long id)
    {
        authorService.deleteAuthor(id);
        return "Author deleted with Id"+id;
    }

}

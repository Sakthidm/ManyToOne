package com.example.ManytoOne.Service;

import com.example.ManytoOne.Entity.Book;
import com.example.ManytoOne.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book saveBook(Book book)
    {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks()
    {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id)
    {
        return bookRepository.findById(id);
    }

    public Book updateBook(Long id, Book bookDetails)
    {
        return bookRepository.findById(id).map(book->{
            book.setTitle(bookDetails.getTitle());
            book.setGenre(bookDetails.getGenre());

            if(bookDetails.getAuthor() != null)
            {
                book.setAuthor(bookDetails.getAuthor());
            }
            return bookRepository.save(book);
        }).orElseThrow(()-> new RuntimeException("Book found with id"+id));
    }

    public void deleteBook(Long id)
    {
        bookRepository.deleteById(id);
    }



}

package com.example.ManytoOne.Service;

import com.example.ManytoOne.Entity.Author;
import com.example.ManytoOne.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author saveAuthor(Author author)
    {
        return authorRepository.save(author);
    }

    public List<Author> getAllAuthors()
    {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Long id)
    {
        return authorRepository.findById(id);
    }

    public Author updateAuthor(Long id, Author authorDetails)
    {
        return authorRepository.findById(id).map(author->{
            author.setName(authorDetails.getName());
            author.setEmail(authorDetails.getEmail());
            if(authorDetails.getBooks() != null)
            {
                authorDetails.getBooks().forEach(book -> book.setAuthor(author));
                author.setBooks(authorDetails.getBooks());
            }
            return authorRepository.save(author);
        }).orElseThrow(()-> new RuntimeException("Author not found with id "+id));
    }
public void deleteAuthor(Long id)
{
     authorRepository.deleteById(id);
}


}

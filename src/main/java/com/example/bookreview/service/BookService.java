package com.example.bookreview.service;

import com.example.bookreview.entity.Book;
import com.example.bookreview.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;



    public List<Book> getAllBooks() {
        List<Book>listOfBooks =  bookRepository.findAll();
        return listOfBooks;
    }

    public Book getBookById(Long id) {
        Book book = bookRepository.getReferenceById(id);
        return book;
    }

    public void addBook(Book book) {
        bookRepository.save(book);
    }

    public List<Book> deleteBookById(Long id) {
        bookRepository.deleteById(id);
        List<Book> listofBooks = bookRepository.findAll();
        return listofBooks;
    }


}

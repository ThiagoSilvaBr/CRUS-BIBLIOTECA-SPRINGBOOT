package com.bn.library.services;

import com.bn.library.models.BookModel;
import com.bn.library.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;


    public List<BookModel> getAllBook(){
        return bookRepository.findAll();
    }

    public Optional<BookModel> getBookById(long id){
        return bookRepository.findById(id);
    }

    public BookModel criarLivro(BookModel bookModel){
        return bookRepository.save((bookModel));
    }

    public BookModel atualizarLivro(Long id, BookModel bookModel){
        BookModel book = bookRepository.findById(id).get();
        book.setTitle(bookModel.getTitle());

        return bookRepository.save(book);
    }

    public void deletarLivro(Long id){
        bookRepository.deleteById(id);
    }
}

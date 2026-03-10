package com.bn.library.controllers;

import com.bn.library.models.BookModel;
import com.bn.library.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livraria")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookModel>> findAll(){
        List<BookModel> request = bookService.getAllBook();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<BookModel>> findById(@PathVariable Long id){
        Optional<BookModel> request = bookService.getBookById(id);
        return ResponseEntity.ok().body(request);
    }

    @PostMapping
    public ResponseEntity<BookModel> salvarLivro(@RequestBody BookModel bookModel){
        BookModel request = bookService.criarLivro(bookModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(request.getId()).toUri();

        return ResponseEntity.created(uri).body(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookModel> atualizarLivro(@PathVariable Long id, @RequestBody BookModel bookModel){
        BookModel request = bookService.atualizarLivro(id,bookModel);
        return ResponseEntity.status(201).body(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarLivro(@PathVariable Long id){
        bookService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }
}

package com.bn.library.repositories;

import com.bn.library.models.BookModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<BookModel,Long> {

    public List<BookModel> findByAuthor(String author);

}



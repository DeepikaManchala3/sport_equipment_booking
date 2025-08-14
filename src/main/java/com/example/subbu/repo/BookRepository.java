package com.example.subbu.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.subbu.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
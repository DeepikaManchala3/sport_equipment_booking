package com.example.subbu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.subbu.model.Book;
import com.example.subbu.repo.BookRepository;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookingRepository;

    @GetMapping("/book")
    public String showForm() {
        return "book"; // templates/book.html
    }
    @PostMapping("/book")
    public String bookEquipment(@RequestParam String username,
                                @RequestParam String equipment,
                                @RequestParam String bookingDate) {
        Book book = new Book();
        book.setUsername(username);
        book.setEquipment(equipment);
        book.setBookingDate(bookingDate);

        bookingRepository.save(book); // saves to MySQL

        return "redirect:/success"; // redirect to a success page
    }
}

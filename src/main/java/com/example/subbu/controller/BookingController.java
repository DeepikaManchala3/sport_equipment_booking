package com.example.subbu.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.subbu.model.Booking;
import com.example.subbu.repo.BookingRepository;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/booking")
    public String bookingPage(Model model) {
        model.addAttribute("bookings", bookingRepository.findAll());
        model.addAttribute("newBooking", new Booking());
        return "booking";
    }

    @PostMapping("/booking")
    public String saveBooking(@ModelAttribute Booking booking) {
        bookingRepository.save(booking);
        return "redirect:/booking";
    }
}
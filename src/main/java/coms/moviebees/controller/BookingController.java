package coms.moviebees.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import coms.moviebees.dto.BookingRequest;
import coms.moviebees.entity.Booking;
import coms.moviebees.repository.BookingRepository;
import coms.moviebees.service.BookingService;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins="http://localhost:3000")
public class BookingController {

    @Autowired
    BookingService bookingService;

    @Autowired
    BookingRepository bookingRepository;

    @PostMapping
    public List<String> bookSeats(@RequestBody BookingRequest request){

        return bookingService.bookSeats(request);

    }

    @GetMapping("/user/{id}")

    public List<Booking> getBookings(@PathVariable Long id){

        return bookingRepository.findByUserId(id);

    }

}
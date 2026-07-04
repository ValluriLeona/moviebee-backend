package coms.moviebees.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import coms.moviebees.entity.Seat;
import  coms.moviebees.repository.SeatRepository;

@RestController
@RequestMapping("/seats")
@CrossOrigin(origins = "http://localhost:3000")
public class SeatController {


    @Autowired
    private SeatRepository seatRepository;

    @GetMapping("/{movieId}")
    public List<Seat> getSeats(@PathVariable Long movieId){

        return seatRepository.findByMovieIdOrderByRowNameAscSeatNumberAsc(movieId);

    }

}
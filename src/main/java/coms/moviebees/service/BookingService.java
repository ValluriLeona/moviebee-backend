package coms.moviebees.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import coms.moviebees.dto.BookingRequest;
import coms.moviebees.entity.Booking;
import coms.moviebees.entity.Movie;
import coms.moviebees.entity.Seat;
import coms.moviebees.entity.User;
import coms.moviebees.repository.BookingRepository;
import coms.moviebees.repository.MovieRepository;
import coms.moviebees.repository.SeatRepository;
import coms.moviebees.repository.UserRepository;

@Service
public class BookingService {

    @Autowired
    private SeatRepository seatRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    UserRepository userRepository;

    @Autowired
    MovieRepository movieRepository;
    public List<String> bookSeats(BookingRequest request) {

        // Validation
        if (request.getPeople() <= 0) {
            throw new RuntimeException("Number of people must be greater than 0.");
        }

        if (request.getPeople() > 13) {
            throw new RuntimeException("Maximum group size is 13.");
        }

        List<Seat> seats =
                seatRepo.findByMovieIdOrderByRowNameAscSeatNumberAsc(request.getMovieId());

        List<Seat> selectedSeats = new ArrayList<>();

        int people = request.getPeople();

        char currentRow = 'A';

        while (currentRow <= 'G') {

            List<Seat> rowSeats = new ArrayList<>();

            for (Seat s : seats) {

                if (s.getRowName().equals(String.valueOf(currentRow))) {

                    rowSeats.add(s);

                }

            }

            int count = 0;

            for (int i = 0; i < rowSeats.size(); i++) {

                if (rowSeats.get(i).getStatus().equals("FREE")) {

                    count++;

                } else {

                    count = 0;

                }

                if (count == people) {

                    selectedSeats.clear();

                    for (int j = i - people + 1; j <= i; j++) {

                        selectedSeats.add(rowSeats.get(j));

                    }

                    break;

                }

            }

            if (!selectedSeats.isEmpty()) {

                break;

            }

            currentRow++;

        }

        if (selectedSeats.isEmpty()) {

            throw new RuntimeException("Contiguous seats not available.");

        }

        List<String> seatNumbers = new ArrayList<>();

        for (Seat s : selectedSeats) {

            s.setStatus("BOOKED");

            seatRepo.save(s);

            seatNumbers.add(s.getRowName() + s.getSeatNumber());

        }

        Booking booking = new Booking();

        User user = userRepository.findById(request.getUserId()).get();

        Movie movie = movieRepository.findById(request.getMovieId()).get();

        booking.setUser(user);

        booking.setMovie(movie);

        booking.setSeats(String.join(",", seatNumbers));

        bookingRepo.save(booking);

        return seatNumbers;
    }

}
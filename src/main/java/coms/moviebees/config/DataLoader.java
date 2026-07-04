package coms.moviebees.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import coms.moviebees.entity.Seat;
import coms.moviebees.repository.SeatRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSeats(SeatRepository seatRepo) {

        return args -> {

            if (seatRepo.count() == 0) {

                for (long movie = 1; movie <= 3; movie++) {

                    for (char row = 'A'; row <= 'G'; row++) {

                        for (int seat = 1; seat <= 13; seat++) {

                            Seat s = new Seat();

                            s.setMovieId(movie);
                            s.setRowName(String.valueOf(row));
                            s.setSeatNumber(seat);
                            s.setStatus("FREE");

                            seatRepo.save(s);

                        }

                    }

                }

                System.out.println("Seats Created Successfully");

            }

        };

    }

}
package coms.moviebees.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import coms.moviebees.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByMovieIdOrderByRowNameAscSeatNumberAsc(Long movieId);

}
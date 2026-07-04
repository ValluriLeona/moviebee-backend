package coms.moviebees.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import coms.moviebees.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long>{

    List<Booking> findByUserId(Long id);

}
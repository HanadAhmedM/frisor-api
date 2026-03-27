package edu.mu25.Frisorapi.repository;

import edu.mu25.Frisorapi.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {

  List<Booking> findByBarberareId(long barberareId);
}

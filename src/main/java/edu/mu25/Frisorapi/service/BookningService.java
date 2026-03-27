package edu.mu25.Frisorapi.service;

import edu.mu25.Frisorapi.Dto.BookingDto;
import edu.mu25.Frisorapi.entity.Barberare;
import edu.mu25.Frisorapi.entity.Booking;
import edu.mu25.Frisorapi.entity.Kund;
import edu.mu25.Frisorapi.repository.BarberareRepository;
import edu.mu25.Frisorapi.repository.BookingRepository;
import edu.mu25.Frisorapi.repository.KundRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookningService {
    private final BookingRepository bookingRepository;
    public final KundRepository kundRepository;
    private final BarberareRepository barberareRepository;

    public BookningService(BookingRepository bookingRepository, KundRepository kundRepository, BarberareRepository barberareRepository) {
        this.bookingRepository = bookingRepository;
        this.kundRepository = kundRepository;
        this.barberareRepository = barberareRepository;
    }
    public BookingDto skapaBookning(BookingDto dto) {
        Kund kund = kundRepository.findById(dto.getKundId()).orElseThrow();
        Barberare barberare = barberareRepository.findById(dto.getBarberareId()).orElseThrow();
        List<Booking> bookings = bookingRepository.findByBarberareId(dto.getBarberareId());
        for (Booking b : bookings) {
            if (b.getDatum().equals(dto.getDatum()) &&
                    b.getTid().equals(dto.getTid())) {
                throw new RuntimeException("Tiden är redan Bokad");
            }
        }
        Booking booking = new Booking();
        booking.setBarberare(barberare);
        booking.setKund(kund);
        booking.setTid(dto.getTid());
        booking.setDatum(dto.getDatum());
        Booking saved = bookingRepository.save(booking);

        BookingDto response = new BookingDto();
        response.setBarberareId(barberare.getId());
        response.setKundId(kund.getId());
        response.setDatum(dto.getDatum());
        response.setTid(dto.getTid());
        response.setId(saved.getId());
       return response;


    }

   public List<BookingDto> getAllBookings() {
       return bookingRepository.findAll().stream().map(b->{
            BookingDto dto = new BookingDto();
            dto.setBarberareId(b.getBarberare().getId());
            dto.setKundId(b.getKund().getId());
            dto.setDatum(b.getDatum());
            dto.setTid(b.getTid());
            return dto;
       }).collect(Collectors.toList());
   }

   public void deleteBooking(long id) {
        bookingRepository.deleteById(id);
   }
}

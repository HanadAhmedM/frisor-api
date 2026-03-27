package edu.mu25.Frisorapi.controller;

import edu.mu25.Frisorapi.Dto.BookingDto;
import edu.mu25.Frisorapi.repository.BookingRepository;
import edu.mu25.Frisorapi.service.BookningService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookningService service;

    public BookingController(BookningService service) {
        this.service = service;
    }

    @PostMapping
    public BookingDto create(@RequestBody BookingDto dto) {
        return service.skapaBookning(dto);
    }

    @GetMapping
    public List<BookingDto> getAll() {
        return service.getAllBookings();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        service.deleteBooking(id);
    }
}
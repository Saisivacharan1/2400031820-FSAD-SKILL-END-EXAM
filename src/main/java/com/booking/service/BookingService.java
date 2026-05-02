package com.booking.service;

import com.booking.model.Booking;
import com.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking addBooking(Booking booking) {
        if (booking.getBookingId() == null) {
            throw new IllegalArgumentException("Booking ID must not be null");
        }

        if (bookingRepository.existsById(booking.getBookingId())) {
            throw new IllegalArgumentException("Booking with ID " + booking.getBookingId() + " already exists");
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }

    public List<Booking> getBookingsByName(String name) {
        return bookingRepository.findByName(name);
    }

    public Booking updateBooking(Long bookingId, Booking updatedBooking) {
        Optional<Booking> existingBooking = bookingRepository.findById(bookingId);

        if (existingBooking.isEmpty()) {
            throw new IllegalArgumentException("Booking with ID " + bookingId + " not found");
        }

        Booking booking = existingBooking.get();

        if (!booking.getBookingId().equals(updatedBooking.getBookingId())) {
            throw new IllegalArgumentException("Booking ID cannot be changed");
        }

        booking.setName(updatedBooking.getName());
        booking.setEmail(updatedBooking.getEmail());
        booking.setPhone(updatedBooking.getPhone());
        booking.setBookingDate(updatedBooking.getBookingDate());
        booking.setStatus(updatedBooking.getStatus());
        booking.setDescription(updatedBooking.getDescription());
        booking.setNumberOfPersons(updatedBooking.getNumberOfPersons());
        booking.setSpecialRequests(updatedBooking.getSpecialRequests());

        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
            throw new IllegalArgumentException("Booking with ID " + bookingId + " not found");
        }
        bookingRepository.deleteById(bookingId);
    }

    public void deleteAllBookings() {
        bookingRepository.deleteAll();
    }
}

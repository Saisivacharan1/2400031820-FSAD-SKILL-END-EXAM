package com.booking.repository;

import com.booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByName(String name);

    List<Booking> findByStatus(String status);

    List<Booking> findByBookingDate(LocalDate bookingDate);

    List<Booking> findByEmail(String email);

    List<Booking> findByPhone(String phone);

    boolean existsByBookingId(Long bookingId);
}

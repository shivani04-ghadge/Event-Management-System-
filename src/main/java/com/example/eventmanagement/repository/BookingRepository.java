package com.example.eventmanagement.repository;

import com.example.eventmanagement.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ✅ Admin Dashboard साठी - शेवटच्या 5 बुकिंग्स
    List<Booking> findTop5ByOrderByBookingDateDesc();

    // ✅ User च्या नावाने बुकिंग्स
    List<Booking> findByCustomerName(String customerName);
}

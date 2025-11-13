package com.example.eventmanagement.service;

import com.example.eventmanagement.model.Booking;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.User;
import com.example.eventmanagement.repository.BookingRepository;
import com.example.eventmanagement.repository.EventRepository;
import com.example.eventmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * नवीन बुकिंग सेव्ह करण्यासाठी
     */
    public void createBooking(Long eventId, String customerName, String customerEmail,
                              Integer numberOfTickets, String username) {

        Event event = eventRepository.findById(eventId).orElse(null);
        User user = userRepository.findByUsername(username);

        if (event != null && user != null) {
            Booking booking = new Booking();
            booking.setEvent(event);
            booking.setUser(user);
            booking.setCustomerName(customerName);
            booking.setCustomerEmail(customerEmail);
            booking.setNumberOfTickets(numberOfTickets);
            booking.setStatus("CONFIRMED");
            booking.setBookingDate(LocalDateTime.now());
            bookingRepository.save(booking);
        }
    }

    /**
     * सर्व बुकिंग्स
     */
    public List<Booking> findAllBookings() {
        return bookingRepository.findAll();
    }

    /**
     * वापरकर्त्यानुसार बुकिंग्स
     */
    public List<Booking> findBookingsByCustomerName(String customerName) {
        return bookingRepository.findByCustomerName(customerName);
    }

    public Optional<Booking> findBookingById(Long id) {
        return bookingRepository.findById(id);
    }
}

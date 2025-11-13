package com.example.eventmanagement.controller;

import com.example.eventmanagement.model.Booking;
import com.example.eventmanagement.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ✅ युजर बुकिंग करतो तेव्हा
    @PostMapping("/bookEvent")
    public String bookEvent(@RequestParam("eventId") Long eventId,
                            @RequestParam("customerName") String customerName,
                            @RequestParam("customerEmail") String customerEmail,
                            @RequestParam("numberOfTickets") Integer numberOfTickets,
                            Principal principal) {

        bookingService.createBooking(eventId, customerName, customerEmail, numberOfTickets, principal.getName());
        return "redirect:/my-bookings";
    }

    // ✅ Admin view (सर्व बुकिंग्स)
    @GetMapping("/admin/bookings")
    public String viewBookings(Model model) {
        List<Booking> bookings = bookingService.findAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/bookings";
    }

    // ✅ युजरच्या स्वतःच्या बुकिंग्स
    @GetMapping("/my-bookings")
    public String myBookings(Model model, Principal principal) {
        String username = principal.getName();
        List<Booking> userBookings = bookingService.findBookingsByCustomerName(username);
        model.addAttribute("bookings", userBookings);
        return "my_bookings";
    }
}

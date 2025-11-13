package com.example.eventmanagement.controller;

import com.example.eventmanagement.model.Booking;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.User;
import com.example.eventmanagement.repository.BookingRepository;
import com.example.eventmanagement.repository.EventRepository;
import com.example.eventmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // ✅ Admin Dashboard
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        long totalUsers = userRepository.count();
        long totalEvents = eventRepository.count();
        long totalBookings = bookingRepository.count();

        List<Booking> recentBookings = bookingRepository.findTop5ByOrderByBookingDateDesc();
        List<Event> upcomingEvents = eventRepository.findTop5ByDateAfterOrderByDateAsc(LocalDate.now());

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalEvents", totalEvents);
        model.addAttribute("totalBookings", totalBookings);
        model.addAttribute("recentBookings", recentBookings);
        model.addAttribute("upcomingEvents", upcomingEvents);

        return "admin-dashboard";
    }

    // ✅ Static report page (Thymeleaf template)
    @GetMapping("/report")
    public String showReportPage() {
        return "admin-report";
    }
}

package com.example.eventmanagement.controller;

import com.example.eventmanagement.model.Booking;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.User;
import com.example.eventmanagement.repository.BookingRepository;
import com.example.eventmanagement.repository.UserRepository;
import com.example.eventmanagement.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // 🔹 Event Dashboard (Admin/User specific)
    @GetMapping("/dashboard")
    public String showDashboard(Model model, Principal principal) {
        User currentUser = userRepository.findByUsername(principal.getName());
        List<Event> events;

        if (currentUser.getRole().equalsIgnoreCase("ROLE_ADMIN")) {
            events = eventService.getAllEvents(); // Admin sees all events
        } else {
            events = eventService.getEventsByUser(currentUser); // User sees their events
        }

        model.addAttribute("events", events);
        return "event-dashboard";
    }

    // 🔹 Show All Events (for users to browse & book)
    @GetMapping
    public String showAllEvents(Model model) {
        List<Event> events = eventService.getAllEvents();
        model.addAttribute("events", events);
        return "events-list"; // You’ll create this page
    }

    // 🔹 View Single Event (Details + Book Now button)
    @GetMapping("/{id}")
    public String viewEventDetails(@PathVariable Long id, Model model) {
        Event event = eventService.getEventById(id);
        model.addAttribute("event", event);
        return "event-details"; // This is your event-details.html
    }

    // 🔹 Book Now (creates booking record)
    @PostMapping("/book/{id}")
    public String bookEvent(@PathVariable Long id,
                            @RequestParam("tickets") Integer tickets,
                            Principal principal,
                            RedirectAttributes redirectAttributes) {

        Event event = eventService.getEventById(id);
        User user = userRepository.findByUsername(principal.getName());

        Booking booking = new Booking();
        booking.setEvent(event);
        booking.setUser(user);
        booking.setCustomerName(user.getUsername());

        booking.setNumberOfTickets(tickets);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        bookingRepository.save(booking);

        redirectAttributes.addFlashAttribute("success", "Booking confirmed for event: " + event.getTitle());
        return "redirect:/my-bookings";
    }

    // 🔹 Create Event Page
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("event", new Event());
        return "create-event";
    }

    // 🔹 Save Event
    @PostMapping("/save")
    public String saveEvent(@ModelAttribute("event") Event event,
                            Principal principal,
                            RedirectAttributes redirectAttributes) {

        User currentUser = userRepository.findByUsername(principal.getName());
        event.setUser(currentUser); // Link event with logged-in user
        eventService.saveEvent(event);

        redirectAttributes.addFlashAttribute("success", "Event created successfully!");
        return "redirect:/events/dashboard";
    }

    // 🔹 Edit Event
    @GetMapping("/edit/{id}")
    public String editEvent(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getEventById(id));
        return "create-event";
    }

    // 🔹 Delete Event
    @GetMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "redirect:/events/dashboard";
    }

    // 🔹 Mock Payment Example (Optional)
    @GetMapping("/pay/{id}")
    public String payEvent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("success", "Payment done for Event ID " + id);
        return "redirect:/events/dashboard";
    }
}

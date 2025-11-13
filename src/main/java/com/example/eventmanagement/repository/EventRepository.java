package com.example.eventmanagement.repository;

import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    // 🔹 Get all events created by a specific user
    List<Event> findByUser(User user);

    // 🔹 Get top 5 upcoming events (future ones)
    List<Event> findTop5ByDateAfterOrderByDateAsc(LocalDate date);
}

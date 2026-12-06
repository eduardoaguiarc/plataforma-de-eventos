package com.plataforma.eventos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.plataforma.eventos.model.EventCategory;

public interface EventCategoryRepository extends JpaRepository<EventCategory, Long> {

    boolean existsByNameIgnoreCase(String name);

    EventCategory findByName(String name);
}

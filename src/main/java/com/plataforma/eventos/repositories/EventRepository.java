package com.plataforma.eventos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.plataforma.eventos.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}

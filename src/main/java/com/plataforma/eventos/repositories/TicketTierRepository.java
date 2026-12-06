package com.plataforma.eventos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.plataforma.eventos.model.TicketTier;

public interface TicketTierRepository extends JpaRepository<TicketTier, Long> {

}

package com.jean.helpdesk_api.repository;

import com.jean.helpdesk_api.model.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TecnicoRepository extends JpaRepository<Tecnico, Long> {
}
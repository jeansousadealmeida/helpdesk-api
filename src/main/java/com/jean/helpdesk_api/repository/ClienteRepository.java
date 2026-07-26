package com.jean.helpdesk_api.repository;

import com.jean.helpdesk_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
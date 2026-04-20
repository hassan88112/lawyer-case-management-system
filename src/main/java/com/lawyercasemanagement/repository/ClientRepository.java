package com.lawyercasemanagement.repository;

import com.lawyercasemanagement.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}

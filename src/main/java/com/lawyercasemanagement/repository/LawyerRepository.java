package com.lawyercasemanagement.repository;

import com.lawyercasemanagement.model.Lawyer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LawyerRepository extends JpaRepository<Lawyer, Long> {
}

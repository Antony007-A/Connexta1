package com.connexta.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.connexta.model.Investor;

public interface InvestorRepository extends JpaRepository<Investor, Long> {
    Optional<Investor> findByEmail(String email);
    boolean existsByEmail(String email);
}

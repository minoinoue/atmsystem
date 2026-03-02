package com.fpt.software.atm_system.repository;

import com.fpt.software.atm_system.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface adminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByUsername(String username);
}

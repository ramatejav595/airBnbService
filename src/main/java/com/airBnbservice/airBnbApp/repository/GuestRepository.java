package com.airBnbservice.airBnbApp.repository;

import com.airBnbservice.airBnbApp.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}
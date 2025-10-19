package com.airBnbservice.airBnbApp.repository;

import com.airBnbservice.airBnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}

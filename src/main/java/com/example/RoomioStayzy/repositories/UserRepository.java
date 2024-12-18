package com.example.RoomioStayzy.repositories;

import com.example.RoomioStayzy.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}

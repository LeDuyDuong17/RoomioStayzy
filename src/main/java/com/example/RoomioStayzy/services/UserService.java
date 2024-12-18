package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.User;
import com.example.RoomioStayzy.repositories.FacilityRepository;
import com.example.RoomioStayzy.repositories.HousingRepository;
import com.example.RoomioStayzy.repositories.UserRepository;

public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User getUserById(Long userId){
        return userRepository.getReferenceById(userId);
    }

}

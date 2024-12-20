package com.example.RoomioStayzy.repositories;

import com.example.RoomioStayzy.entities.Housing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HousingRepository extends JpaRepository<Housing, Long> {
    List<Housing> findByAddressContainingAndStatusAndHouseType(String address, Housing.Status status, Housing.HouseType houseType);

    List<Housing> findByAddressContainingAndStatus(String address, Housing.Status status);

    List<Housing> findByAddressContainingAndHouseType(String address, Housing.HouseType houseType);

    List<Housing> findByStatusAndHouseType(Housing.Status status, Housing.HouseType houseType);

    List<Housing> findByAddressContaining(String address);

    List<Housing> findByStatus(Housing.Status status);

    List<Housing> findByHouseType(Housing.HouseType houseType);

}
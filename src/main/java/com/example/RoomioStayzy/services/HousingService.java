package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.Facility;
import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.entities.User;
import com.example.RoomioStayzy.repositories.FacilityRepository;
import com.example.RoomioStayzy.repositories.HousingRepository;
import com.example.RoomioStayzy.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HousingService {

    private static final Logger log = LoggerFactory.getLogger(HousingService.class);
    private final HousingRepository housingRepository;
    private  final UserRepository userRepository;


    public HousingService(HousingRepository housingRepository, FacilityRepository facilityRepository, UserRepository userRepository) {
        this.housingRepository = housingRepository;
        this.userRepository = userRepository;
    }
    public Housing saveHousing(Housing housing) {
        return housingRepository.save(housing);
    }
    public List<Housing> getAllHousings() {
        return housingRepository.findAll();
    }
    public List<Housing> getHousingsByCriteria(String address, Housing.Status status, Housing.HouseType houseType) {
        if (address != null && status != null && houseType != null) {
            return housingRepository.findByAddressContainingAndStatusAndHouseType(address, status, houseType);
        } else if (address != null && status != null) {
            return housingRepository.findByAddressContainingAndStatus(address, status);
        } else if (address != null && houseType != null) {
            return housingRepository.findByAddressContainingAndHouseType(address, houseType);
        } else if (status != null && houseType != null) {
            return housingRepository.findByStatusAndHouseType(status, houseType);
        } else if (address != null) {
            return housingRepository.findByAddressContaining(address);
        } else if (status != null) {
            return housingRepository.findByStatus(status);
        } else if (houseType != null) {
            return housingRepository.findByHouseType(houseType);
        } else {
            return housingRepository.findAll();
        }
    }
    public Housing getHousingById(Long id) {
        Optional<Housing> housing = housingRepository.findById(id);
        if (housing.isPresent()) {
            return housing.get();
        } else {
            throw new RuntimeException("Housing not found with ID: " + id);
        }
    }
    public List<Housing> getHousingsByStatus(Housing.Status status) {
        return housingRepository.findByStatus(status);
    }

    @Transactional
    public void addHousingAndFacilities(Housing housing) {
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("User not found with ID 1"));
        housing.setOwner(user);
        log.debug(String.valueOf(housing.getFacilities().size()));
        for (Facility facility : housing.getFacilities()) {
            facility.setHousing(housing);
        }
        housingRepository.save(housing);
    }
    public void updateHousing(Housing housing){
        housingRepository.save(housing);
    }
    public void deleteHousing(Long id){
        housingRepository.deleteById(id);
    }

}

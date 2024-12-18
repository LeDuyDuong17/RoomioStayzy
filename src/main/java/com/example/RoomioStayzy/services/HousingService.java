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
    private final FacilityRepository facilityRepository;
    private  final UserRepository userRepository;


    public HousingService(HousingRepository housingRepository, FacilityRepository facilityRepository, UserRepository userRepository) {
        this.housingRepository = housingRepository;
        this.facilityRepository = facilityRepository;
        this.userRepository = userRepository;
    }

    // Lấy tất cả các Housing
    public List<Housing> getAllHousings() {
        return housingRepository.findAll();
    }

    // Lấy Housing theo ID
    public Housing getHousingById(Long id) {
        Optional<Housing> housing = housingRepository.findById(id);
        if (housing.isPresent()) {
            return housing.get();
        } else {
            throw new RuntimeException("Housing not found with ID: " + id);
        }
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

    // Tìm kiếm Housing dựa trên tên (có thể mở rộng thêm tiêu chí)
//    public List<Housing> searchHousings(String name, String status) {
//        if (name != null && status != null) {
//            return housingRepository.findByNameContainingIgnoreCaseAndStatus(name, Housing.Status.valueOf(status));
//        } else if (name != null) {
//            return housingRepository.findByNameContainingIgnoreCase(name);
//        } else if (status != null) {
//            return housingRepository.findByStatus(Housing.Status.valueOf(status));
//        } else {
//            return getAllHousings();
//        }
//    }
}

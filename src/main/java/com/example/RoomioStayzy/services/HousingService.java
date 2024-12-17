package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.repositories.HousingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HousingService {

    private final HousingRepository housingRepository;

    public HousingService(HousingRepository housingRepository) {
        this.housingRepository = housingRepository;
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

    // Thêm hoặc cập nhật Housing
    public Housing saveOrUpdateHousing(Housing housing) {
        return housingRepository.save(housing);
    }

    // Xóa Housing theo ID
    public void deleteHousing(Long id) {
        if (housingRepository.existsById(id)) {
            housingRepository.deleteById(id);
        } else {
            throw new RuntimeException("Cannot delete Housing. ID not found: " + id);
        }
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

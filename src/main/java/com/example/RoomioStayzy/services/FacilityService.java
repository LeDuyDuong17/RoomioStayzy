package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.Facility;
import com.example.RoomioStayzy.entities.Housing;
import com.example.RoomioStayzy.repositories.FacilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacilityService {

    private final FacilityRepository facilityRepository;

    public FacilityService(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    public List<Facility> getFacilitiesByHousing(Housing housing) {
        return facilityRepository.findByHousing(housing);
    }

    public List<Facility> searchFacilities(String name, Boolean available, Double minCost, Double maxCost) {
        if (minCost != null && maxCost != null) {
            return facilityRepository.findByCostBetween(minCost, maxCost);
        } else if (name != null) {
            return facilityRepository.findByNameContainingIgnoreCase(name);
        } else if (available != null) {
            return facilityRepository.findByAvailable(available);
        }
        return facilityRepository.findAll();
    }

    public Facility saveFacility(Facility facility) {
        return facilityRepository.save(facility);
    }

    public void deleteFacility(Long id) {
        facilityRepository.deleteById(id);
    }
}

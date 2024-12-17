package com.example.RoomioStayzy.repositories;

import com.example.RoomioStayzy.entities.Housing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HousingRepository extends JpaRepository<Housing, Long> {
    List<Housing> findByNameContainingIgnoreCase(String name);
    List<Housing> findByAddressContainingIgnoreCase(String address);

    List<Housing> findByStatus(Housing.Status status);
    List<Housing> findByPriceBetween(Double minPrice, Double maxPrice);

    @Query("SELECT h FROM Housing h WHERE h.latitude BETWEEN :minLat AND :maxLat AND h.longitude BETWEEN :minLng AND :maxLng")
    List<Housing> findByLocation(@Param("minLat") Double minLat, @Param("maxLat") Double maxLat,
                                 @Param("minLng") Double minLng, @Param("maxLng") Double maxLng);

    @Query("SELECT h FROM Housing h WHERE " +
            "(:name IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:status IS NULL OR h.status = :status) AND " +
            "(:minPrice IS NULL OR h.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR h.price <= :maxPrice)")
    List<Housing> searchHousings(
            @Param("name") String name,
            @Param("status") Housing.Status status,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice);

    Page<Housing> findByStatus(Housing.Status status, Pageable pageable);
}
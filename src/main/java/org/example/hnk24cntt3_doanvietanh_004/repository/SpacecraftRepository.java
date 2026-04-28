package org.example.hnk24cntt3_doanvietanh_004.repository;

import org.example.hnk24cntt3_doanvietanh_004.model.entity.Spacecraft;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SpacecraftRepository extends JpaRepository<Spacecraft, Long> {

    @Query("SELECT s FROM Spacecraft s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.manufacturer) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Spacecraft> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
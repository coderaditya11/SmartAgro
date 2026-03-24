package com.example.demo.organic.repository;

import com.example.demo.organic.entity.OrganicFertilizer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FertiliserRepository extends JpaRepository<OrganicFertilizer,Long> {
    List<OrganicFertilizer> findByCropIgnoreCase(String crop);

}

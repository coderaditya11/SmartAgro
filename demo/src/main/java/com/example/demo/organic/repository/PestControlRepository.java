package com.example.demo.organic.repository;

import com.example.demo.organic.entity.PestControl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PestControlRepository extends JpaRepository<PestControl,Long> {
    List<PestControl> findByPestNameIgnoreCase(String pestName);

}

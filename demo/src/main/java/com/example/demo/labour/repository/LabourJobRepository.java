package com.example.demo.labour.repository;

import com.example.demo.labour.entity.LabourJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LabourJobRepository extends JpaRepository<LabourJob,Long> {

    Optional<LabourJob> findById(Long id);
}

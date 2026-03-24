package com.example.demo.labour.repository;

import com.example.demo.labour.entity.Labour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabourRepository extends JpaRepository<Labour,Long> {
    List<Labour> findBySkillAndAvailableTrue(String skill);

}

package com.example.demo.labour.repository;

import com.example.demo.labour.entity.LabourBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabourBookingRepository extends JpaRepository<LabourBooking,Long> {


    List<LabourBooking> findByJobId(Long jobId);
    List<LabourBooking> findByLabourId(Long labourId);

}

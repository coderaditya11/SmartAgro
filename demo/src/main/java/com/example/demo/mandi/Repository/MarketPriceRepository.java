package com.example.demo.mandi.Repository;

import com.example.demo.mandi.entity.MarketPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MarketPriceRepository extends JpaRepository<MarketPrice,Long> {
    Optional<MarketPrice> findByCropName(String cropName);

}

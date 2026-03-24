package com.example.demo.mandi.service;

import java.util.List;
import java.util.Map;

public interface MandiDataProvider {
    List<Map<String,Object>> fetchMandiPrices(
            String state,
            String district
    );
}

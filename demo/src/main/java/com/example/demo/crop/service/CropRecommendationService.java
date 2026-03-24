package com.example.demo.crop.service;

import com.example.demo.crop.entity.Crop;
import com.example.demo.crop.repository.CropRepository;
import com.example.demo.crop.dto.CropResult;
import com.example.demo.crop.dto.FarmInput;
import com.example.demo.weather.dto.WeatherResponse;
import com.example.demo.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CropRecommendationService {

    @Autowired
    private CropRepository cropRepository;

    @Autowired
    private WeatherService weatherService;

    public List<CropResult> recommendCrops(FarmInput input){

        WeatherResponse weather = weatherService.getWeather(input.getLat(), input.getLon());
        double temperature = weather.getTemperature();
        double humidity = weather.getHumidity();
        double rainfall = weather.getRainfall();

        List<Crop> crops = cropRepository.findAll();

        List<CropResult> results = new ArrayList<>();

        for(Crop crop : crops){

            int score = 0;

            //Soil type(30)
            if(crop.getSoilType().equalsIgnoreCase(input.getSoilType())){
                score += 30;
            }

            //temperature(20)
            if(temperature >= crop.getMinTemp()
                    && temperature <= crop.getMaxTemp()){
                score += 20;
            }

            //Rainfall(20)
            if(rainfall>= crop.getMinRainfall()
                  && rainfall <= crop.getMaxRainfall()){
                score += 20;
            }

            //ph(10)
            if (input.getPh() >= crop.getMinPh()
                    && input.getPh() <= crop.getMaxPh()) {
                score += 10;
            }

            // Humidity (10)
            if (humidity >= crop.getMinHumidity()
                    && humidity <= crop.getMaxHumidity()) {
                score += 10;
            }

            // Season (10)
            if (crop.getSeason().equalsIgnoreCase(input.getSeason())) {
                score += 10;
            }

            results.add(new CropResult(crop.getName(),score));

        }

        //sort by score
        results.sort((a,b) -> b.getScore() - a.getScore());

        //return top 5
        return results.stream().limit(5).toList();


    }
}

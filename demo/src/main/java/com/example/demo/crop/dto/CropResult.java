package com.example.demo.crop.dto;

public class CropResult {

    private String cropName;
    private int score;

    public CropResult(String cropName, int score) {
        this.cropName = cropName;
        this.score = score;
    }

    public String getCropName() {
        return cropName;
    }

    public int getScore() {
        return score;
    }
}
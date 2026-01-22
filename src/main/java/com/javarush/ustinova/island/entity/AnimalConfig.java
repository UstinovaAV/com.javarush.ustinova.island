package com.javarush.ustinova.island.entity;

import java.util.Map;

public class AnimalConfig {
    private String name;
    private String icon;
    private double maxWeight;
    private int maxAmount;
    private int maxSpeed;
    private double maxFood;
    private int startCount;
    private Map<String, Integer> eatingProbabilities;

    public String getName() {
        return name;
    }

    public String getIcon() {
        return icon;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public int getMaxAmount() {
        return maxAmount;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public double getMaxFood() {
        return maxFood;
    }

    public int getStartCount() {
        return startCount;
    }

    public Map<String, Integer> getEatingProbabilities() {
        return eatingProbabilities;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setMaxWeight(double maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void setMaxAmount(int maxAmount) {
        this.maxAmount = maxAmount;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void setMaxFood(double maxFood) {
        this.maxFood = maxFood;
    }

    public void setStartCount(int startCount) {
        this.startCount = startCount;
    }

}
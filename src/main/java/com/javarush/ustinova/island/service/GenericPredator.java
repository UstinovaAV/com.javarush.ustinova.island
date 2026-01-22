package com.javarush.ustinova.island.service;


import com.javarush.ustinova.island.entity.AnimalConfig;
import com.javarush.ustinova.island.entity.Predator;

public class GenericPredator extends Predator {
    public GenericPredator(AnimalConfig config) {
        this.config = config;
        this.name = config.getName();
        this.icon = config.getIcon();
        this.weight = config.getMaxWeight();
        this.maxOnCell = config.getMaxAmount();

    }
}
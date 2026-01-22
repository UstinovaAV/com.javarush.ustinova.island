package com.javarush.ustinova.island.service;

import com.javarush.ustinova.island.entity.AnimalConfig;
import com.javarush.ustinova.island.entity.Herbivore;

public class GenericHerbivore extends Herbivore {
    public GenericHerbivore(AnimalConfig config) {
        this.config = config;
        this.name = config.getName();
        this.icon = config.getIcon();
        this.weight = config.getMaxWeight();
        this.maxOnCell = config.getMaxAmount();

    }
}
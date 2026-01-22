package com.javarush.ustinova.island.model;

import com.javarush.ustinova.island.entity.Animal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.javarush.ustinova.island.entity.Plant;


public class Location {
    private final int x, y;
    private final Plant plant;
    private final Map<Animal, Integer> animals = new ConcurrentHashMap<>();

    public Location(int x, int y, int initialPlants) {
        this.x = x;
        this.y = y;
        this.plant = new Plant(initialPlants);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Plant getPlant() { return plant; }
    public Map<Animal, Integer> getAnimals() { return animals; }

    public void addAnimal(Animal animal) {
        if (animal.isAlive()) {
            animals.merge(animal, 1, Integer::sum);
        }
    }

    public void removeAnimal(Animal animal) {
        animals.computeIfPresent(animal, (k, v) -> v > 1 ? v - 1 : null);
    }
}


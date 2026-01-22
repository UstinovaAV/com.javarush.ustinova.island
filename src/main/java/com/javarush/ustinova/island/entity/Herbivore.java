package com.javarush.ustinova.island.entity;

import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.model.Location;

public abstract class Herbivore extends Animal {
    @Override
    public void eat(Location location) {
        Plant plant = location.getPlant();
            if (plant.getCount() > 0) {
            plant.setCount(plant.getCount() - 1);
        }
    }

    @Override
    public void move(Location from, Island island) {
        int dx = (int) (Math.random() * 3) - 1;
        int dy = (int) (Math.random() * 3) - 1;
        int newX = from.getX() + dx;
        int newY = from.getY() + dy;
        if (newX >= 0 && newX < island.getWidth() && newY >= 0 && newY < island.getHeight()) {
            island.getCell(newX, newY).addAnimal(this);
            from.removeAnimal(this);
        }
    }

    @Override
    public void multiply(Location location) {
        if (location.getAnimals().getOrDefault(this, 0) >= 2) {
            location.addAnimal(this.clone());
        }
    }
}
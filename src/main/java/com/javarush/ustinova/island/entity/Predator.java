package com.javarush.ustinova.island.entity;
import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.model.Location;
import java.util.Map;

public abstract class Predator extends Animal {
    @Override
    public void eat(Location location) {
        for (Map.Entry<Animal, Integer> entry : location.getAnimals().entrySet()) {
            Animal prey = entry.getKey();
            if (prey == this || !prey.isAlive()) continue;

            String preyName = prey.getClass().getSimpleName().toLowerCase();
            Integer chance = config.getEatingProbabilities() != null ? config.getEatingProbabilities().get(preyName) : 0;
            if (chance != null && rollChance(chance)) {
                prey.die();
                location.removeAnimal(prey);
                break;
            }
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
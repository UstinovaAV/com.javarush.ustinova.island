package com.javarush.ustinova.island.entity;

import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.model.Location;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Animal implements Eatable, Cloneable {
    protected String name;
    protected String icon;
    protected double weight;
    protected int maxOnCell;
    protected volatile boolean alive = true;
    protected AnimalConfig config;
    protected double currentFullness = 0.0;

    public abstract void eat(Location location);
    public abstract void move(Location from, Island island);
    public abstract void multiply(Location location);

    public void starve() {
        if (!alive) {
            return;
        }
            currentFullness -= 1.0;

        if (currentFullness <= 0) {
            die();
        }
    }
    public void die() {
        this.alive = false;
    }

    protected boolean rollChance(int percent) {
        return ThreadLocalRandom.current().nextInt(100) < percent;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }
    public String getIcon() {
        return icon;
    }
    public boolean isAlive() {
        return alive;
    }

    @Override
    public Animal clone() {
        try {
            return (Animal) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

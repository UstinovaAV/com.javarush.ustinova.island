package com.javarush.ustinova.island.entity;
import java.util.concurrent.atomic.AtomicInteger;

public class Plant implements Eatable {
    private static final double WEIGHT_PER_UNIT = 1.0;

    private final AtomicInteger count;

    public Plant(int initialCount) {
        this.count = new AtomicInteger(Math.max(0, initialCount));
    }

    @Override
    public double getWeight() {
        return WEIGHT_PER_UNIT;
    }

    public int getCount() {
        return count.get();
    }

        public void setCount(int newCount) {
        count.set(Math.max(0, newCount));
    }
}
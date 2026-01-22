package com.javarush.ustinova.island.service;

import com.javarush.ustinova.island.entity.Plant;
import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.model.Location;
import com.javarush.ustinova.island.entity.Animal;
import java.util.Map;
import java.util.concurrent.*;

public class SimulationEngine {
    private final Island island;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);
    private final ExecutorService workerPool;
    private final long tickDurationMs;

    public SimulationEngine(Island island, int maxThreads, long tickDurationMs) {
        this.island = island;
        this.workerPool = Executors.newFixedThreadPool(maxThreads);
        this.tickDurationMs = tickDurationMs;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(this::tick, 0, tickDurationMs, TimeUnit.MILLISECONDS);
    }

    private void tick() {
        try {
                for (int x = 0; x < island.getWidth(); x++) {
                for (int y = 0; y < island.getHeight(); y++) {
                    Plant plant = island.getCell(x, y).getPlant();
                    plant.setCount(plant.getCount() + 5);
                }
            }

                for (int x = 0; x < island.getWidth(); x++) {
                for (int y = 0; y < island.getHeight(); y++) {
                    Location loc = island.getCell(x, y);
                    workerPool.submit(() -> processLocation(loc));
                }
            }

            printStatistics();
        } catch (Exception e) {
            System.err.println("❌ Ошибка в tick():");
            e.printStackTrace();
        }
    }

    private void processLocation(Location location) {
        synchronized (location) {
            Animal[] animals = location.getAnimals().keySet().toArray(new Animal[0]);

               for (Animal animal : animals) {
                if (animal.isAlive()) {
                    animal.eat(location);
                    animal.multiply(location);
                }
            }


            for (Animal animal : animals) {
                if (animal.isAlive()) {
                 animal.starve();
                 animal.move(location, island);
                }
            }
        }
    }

    private void printStatistics() {
        System.out.println("\n    СТАТИСТИКА ");
        for (String species : AnimalFactory.getAllSpecies()) {
            int total = 0;
            for (int x = 0; x < island.getWidth(); x++) {
                for (int y = 0; y < island.getHeight(); y++) {
                    Location loc = island.getCell(x, y);
                    for (Map.Entry<Animal, Integer> entry : loc.getAnimals().entrySet()) {
                        if (entry.getKey().getName().equalsIgnoreCase(species)) {
                            total += entry.getValue();
                        }
                    }
                }
            }
            String icon = "❓";
            if (!AnimalFactory.getAllSpecies()[0].isEmpty()) {
                try {
                    Animal a = AnimalFactory.createAnimal(species);
                    icon = a.getIcon();
                } catch (Exception ignored) {}
            }
            System.out.printf("%s %s = %d%n", icon, species, total);
        }
        System.out.println("==================\n");
    }

    public void shutdown() {
        scheduler.shutdown();
        workerPool.shutdown();
    }
}
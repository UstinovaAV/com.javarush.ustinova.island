package com.javarush.ustinova.island.service;

import com.javarush.ustinova.island.entity.*;
import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.model.Location;
import com.javarush.ustinova.island.util.YamlLoader;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class AnimalFactory {

    private static final Map<String, AnimalConfig> CONFIG_CACHE = new HashMap<>();
    private static final String[] HERBIVORES = {"boar", "buffalo", "caterpillar", "deer", "duck", "goat", "horse", "mouse", "rabbit", "sheep"};
    private static final String[] PREDATORS = {"bear", "eagle", "fox", "snake", "wolf"};

    public static Animal createAnimal(String species) {
        loadConfigIfNeeded(species);
        AnimalConfig config = CONFIG_CACHE.get(species);

        if (isPredator(species)) {
            return new GenericPredator(config);
        } else {
            return new GenericHerbivore(config);
        }
    }

    private static void loadConfigIfNeeded(String species) {
        if (!CONFIG_CACHE.containsKey(species)) {
            String folder = isPredator(species) ? "predators" : "herbivores";
            String path = "config/animals/" + folder + "/" + species + ".yaml";
            CONFIG_CACHE.put(species, YamlLoader.loadYaml(path, AnimalConfig.class));
        }
    }

    private static boolean isPredator(String species) {
        for (String p : PREDATORS) if (p.equals(species)) return true;
        return false;
    }

    public static void spawnInitialAnimals(Island island) {
        System.out.println("🎯 Заселение организмов ");
        for (String species : getAllSpecies()) {
            loadConfigIfNeeded(species);
            AnimalConfig config = CONFIG_CACHE.get(species);

            if (config == null) {
                System.err.println("❌ config не загружен для: " + species);
                continue;
            }

            System.out.println("   ➕ " + species + ": " + config.getStartCount());
            for (int i = 0; i < config.getStartCount(); i++) {
                Animal animal = createAnimal(species);
                int x = ThreadLocalRandom.current().nextInt(island.getWidth());
                int y = ThreadLocalRandom.current().nextInt(island.getHeight());
                island.getCell(x, y).addAnimal(animal);
            }
        }

        int totalAnimals = 0;
        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {
                Location loc = island.getCell(x, y);
                for (int count : loc.getAnimals().values()) {
                    totalAnimals += count;
                }
            }
        }
        System.out.println("📊 Общее количество организмов на острове: " + totalAnimals);
   }

    public static String[] getAllSpecies() {
        String[] all = new String[HERBIVORES.length + PREDATORS.length];
        System.arraycopy(HERBIVORES, 0, all, 0, HERBIVORES.length);
        System.arraycopy(PREDATORS, 0, all, HERBIVORES.length, PREDATORS.length);
        return all;

    }
}


package com.javarush.ustinova.island;

import java.util.Map;

import com.javarush.ustinova.island.model.Island;
import com.javarush.ustinova.island.service.AnimalFactory;
import com.javarush.ustinova.island.service.SimulationEngine;
import com.javarush.ustinova.island.util.YamlLoader;

public class Main {
    public static void main(String[] args) {
        Map<String, Object> simConfig = YamlLoader.loadYaml("simulation.yaml", Map.class);
        Map<String, Object> islandCfg = (Map<String, Object>) simConfig.get("island");
        Map<String, Object> simCfg = (Map<String, Object>) simConfig.get("simulation");

        int width = (int) islandCfg.get("width");
        int height = (int) islandCfg.get("height");
        int initialPlants = (int) islandCfg.get("initialPlantsPerCell");
        long tickMs = ((Number) simCfg.get("tickDurationMs")).longValue();
        int threads = (int) simCfg.get("maxThreads");

        Island island = new Island(width, height, initialPlants);

        AnimalFactory.spawnInitialAnimals(island);

       SimulationEngine engine = new SimulationEngine(island, threads, tickMs);
        engine.start();

        Runtime.getRuntime().addShutdownHook(new Thread(engine::shutdown));
        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
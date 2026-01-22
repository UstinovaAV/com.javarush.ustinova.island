package com.javarush.ustinova.island.model;

public class Island {
    private final Location[][] grid;
    private final int width;
    private final int height;

    public Island(int width, int height, int initialPlants) {
        this.width = width;
        this.height = height;
        this.grid = new Location[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Location(x, y, initialPlants);
            }
        }
    }

    public Location getCell(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return grid[x][y];
        }
        return null;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
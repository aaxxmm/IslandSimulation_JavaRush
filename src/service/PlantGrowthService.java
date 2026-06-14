// рост растений
package service;

import model.update.Island;
import model.update.Cell;

public class PlantGrowthService {
    private final Island island;

    public PlantGrowthService(Island island) {
        this.island = island;
    }

    public void growAllPlants() {
        int grown = 0;

        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {
                Cell cell = island.getCell(x, y);
                cell.growGrass();
                if (cell.getGrass() > 0) grown++;
            }
        }

        if (grown > 0) {
            // System.out.println("🌱 Трава подросла на " + grown + " клетках");
        }
    }
}
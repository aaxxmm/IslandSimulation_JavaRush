// Лошадь

package model.herbivores;

import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.MoveService;

public class Horse extends Herbivore {

    public Horse(int x, int y) {
        super(AnimalKind.HORSE, x, y);
    }

    @Override
    public void eat(Cell cell) {
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(1.0);
           // System.out.println("🐎 Лошадь съела траву");
        }
    }

    @Override
    public void move(Island island) {
        MoveService.move(this, island);
    }

    @Override
    public void reproduce() {
        // Логика размножения в ReproduceService
    }
}
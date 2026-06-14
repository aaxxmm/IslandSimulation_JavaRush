// Буйвол

package model.herbivores;

import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.MoveService;

public class Buffalo extends Herbivore {

    public Buffalo(int x, int y) {
        super(AnimalKind.BUFFALO, x, y);
    }

    @Override
    public void eat(Cell cell) {
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(1.0);
            //System.out.println("🐃 Буйвол съел траву");
        }
    }

    @Override
    public void move(Island island) {
        MoveService.move(this, island);
    }

    @Override
    public void reproduce() {
        // Будет в ReproduceService
    }
}


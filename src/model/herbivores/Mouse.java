//

package model.herbivores;

import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.MoveService;

public class Mouse extends Herbivore {

    public Mouse(int x, int y) {
        super(AnimalKind.MOUSE, x, y);
    }

    @Override
    public void eat(Cell cell) {
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.05);
            // Без вывода (их много)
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
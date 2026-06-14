//(Гусеница)

package model.herbivores;

import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.MoveService;

public class Caterpillar extends Herbivore {

    public Caterpillar(int x, int y) {
        super(AnimalKind.CATERPILLAR, x, y);
    }

    @Override
    public void eat(Cell cell) {
        // Гусеницы едят траву
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.1);
            // Без вывода в консоль (их много)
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
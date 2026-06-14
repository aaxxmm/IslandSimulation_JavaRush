package model.herbivores;

import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.MoveService;

public class Rabbit extends Herbivore {

    public Rabbit(int x, int y) {
        super(AnimalKind.RABBIT, x, y);
    }

    @Override
    public void eat(Cell cell) {
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.3);
            // Можно добавить вывод, но кроликов много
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
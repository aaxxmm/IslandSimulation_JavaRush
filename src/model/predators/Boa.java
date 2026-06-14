// Удав

package model.predators;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Predator;
import service.EatTable;
import service.MoveService;

public class Boa extends Predator {

    public Boa(int x, int y) {
        super(AnimalKind.SNAKE, x, y);  // SNAKE = удав
    }

    @Override
    public void eat(Cell cell) {
        for (Animal prey : cell.getAnimals()) {
            if (prey == this) continue;

            if (EatTable.canEat(AnimalKind.SNAKE, prey.getAnimalKind())) {
                if (EatTable.isEaten(AnimalKind.SNAKE, prey.getAnimalKind())) {
                    cell.removeAnimal(prey);
                    addFood(prey.getAnimalKind().weight);
                   // System.out.println("🐍 Удав съел " + prey.getAnimalKind().name());
                    return;
                }
            }
        }
    }

    @Override
    public void move(Island island) {
        MoveService.move(this, island);
    }

    @Override
    public void reproduce() {
        // Логика размножения
    }
}

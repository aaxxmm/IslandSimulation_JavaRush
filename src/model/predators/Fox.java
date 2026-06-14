//

package model.predators;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Predator;
import service.EatTable;
import service.MoveService;

public class Fox extends Predator {

    public Fox(int x, int y) {
        super(AnimalKind.FOX, x, y);
    }

    @Override
    public void eat(Cell cell) {
        // Хищник ищет добычу
        for (Animal prey : cell.getAnimals()) {
            if (prey == this) continue;

            if (EatTable.canEat(AnimalKind.FOX, prey.getAnimalKind())) {
                if (EatTable.isEaten(AnimalKind.FOX, prey.getAnimalKind())) {
                    cell.removeAnimal(prey);
                    addFood(prey.getAnimalKind().weight);
                  //  System.out.println("🦊 Лиса съела " + prey.getAnimalKind().name());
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
        // Логика размножения в ReproduceService
    }
}
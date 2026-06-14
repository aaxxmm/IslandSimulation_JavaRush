//медведь

package model.predators;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Predator;
import service.EatTable;
import service.MoveService;

public class Bear extends Predator {

    public Bear(int x, int y) {
        super(AnimalKind.BEAR, x, y);
    }

    @Override
    public void eat(Cell cell) {
        // Медведь всеядный: сначала ищет животных
        for (Animal prey : cell.getAnimals()) {
            if (prey == this) continue;

            if (EatTable.canEat(AnimalKind.BEAR, prey.getAnimalKind())) {
                if (EatTable.isEaten(AnimalKind.BEAR, prey.getAnimalKind())) {
                    cell.removeAnimal(prey);
                    addFood(prey.getAnimalKind().weight);
                   // System.out.println("🐻 Медведь съел " + prey.getAnimalKind().name());
                    return;
                }
            }
        }

        // Если нет добычи - ест траву
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.5);
            //System.out.println("🐻 Медведь съел траву");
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
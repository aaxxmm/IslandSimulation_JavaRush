// Орел

package model.predators;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Predator;
import service.EatTable;
import service.MoveService;

public class Eagle extends Predator {

    public Eagle(int x, int y) {
        super(AnimalKind.EAGLE, x, y);
    }

    @Override
    public void eat(Cell cell) {
        for (Animal prey : cell.getAnimals()) {
            if (prey == this) continue;

            if (EatTable.canEat(AnimalKind.EAGLE, prey.getAnimalKind())) {
                if (EatTable.isEaten(AnimalKind.EAGLE, prey.getAnimalKind())) {
                    cell.removeAnimal(prey);
                    addFood(prey.getAnimalKind().weight);
                    //System.out.println("🦅 Орёл съел " + prey.getAnimalKind().name());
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
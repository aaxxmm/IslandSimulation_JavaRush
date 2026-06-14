//Утка (ест гусениц)

package model.herbivores;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.EatTable;
import service.MoveService;

public class Duck extends Herbivore {

    public Duck(int x, int y) {
        super(AnimalKind.DUCK, x, y);
    }

    @Override
    public void eat(Cell cell) {
        // Сначала ищем гусеницу
        for (Animal animal : cell.getAnimals()) {
            if (animal.getAnimalKind() == AnimalKind.CATERPILLAR) {
                if (EatTable.isEaten(AnimalKind.DUCK, AnimalKind.CATERPILLAR)) {
                    cell.removeAnimal(animal);
                    addFood(animal.getAnimalKind().weight);
                    //System.out.println("🦆 Утка съела гусеницу!");
                    return;
                }
            }
        }

        // Если нет гусеницы - едим траву
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.5);
           // System.out.println("🦆 Утка съела траву");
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
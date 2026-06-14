// кабан

package model.herbivores;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import model.update.Herbivore;
import service.EatTable;
import service.MoveService;

public class Boar extends Herbivore {

    public Boar(int x, int y) {
        super(AnimalKind.BOAR, x, y);  // PIG = кабан
    }

    @Override
    public void eat(Cell cell) {
        // Кабан всеядный: сначала ищет гусениц
        for (Animal animal : cell.getAnimals()) {
            if (animal.getAnimalKind() == AnimalKind.CATERPILLAR) {
                if (EatTable.isEaten(AnimalKind.BOAR, AnimalKind.CATERPILLAR)) {
                    cell.removeAnimal(animal);
                    addFood(animal.getAnimalKind().weight);
                    //System.out.println("🐗 Кабан съел гусеницу!");
                    return;
                }
            }
        }

        // Если нет гусениц - ест траву
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            addFood(0.5);
           // System.out.println("🐗 Кабан съел траву");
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
package service;

import model.update.Animal;
import model.update.Cell;

public class EatService {

    // Для травоядных
    public boolean eatGrass(Animal animal, Cell cell) {
        if (cell.getGrass() > 0 && cell.eatGrass()) {
            animal.addFood(0.5);  // насыщение от травы
            return true;
        }
        return false;
    }

    // Для хищников (будет позже)
    public boolean eatAnimal(Animal predator, Cell cell) {
        // Логика охоты
        return false;
    }

} // cloae class EatService

package model.update;
import service.MoveService;

public abstract class Predator extends Animal {

    public Predator(AnimalKind animalKind, int x, int y) {
        super(animalKind, x, y);
    }


    @Override
    public void reproduce() {
        // Будет переопределено в конкретных классах
    }

    @Override
    public void eat(Cell cell) {
// Хищники едят других животных
    }

    @Override
    public void move(Island island) {
        MoveService.move(this, island);
    }
}

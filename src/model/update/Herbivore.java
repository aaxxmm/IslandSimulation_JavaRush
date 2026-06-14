package model.update;

import service.MoveService;
import service.EatService;

public abstract class Herbivore extends Animal {

    protected final EatService eatService;

    public Herbivore(AnimalKind animalKind, int x, int y) {
        super(animalKind, x, y);
        this.eatService = new EatService();
    }

    @Override
    public void reproduce() {
    // Будет переопределено в конкретных классах
        // Например: Rabbit, Deer, Horse
    }

    @Override
    public void eat(Cell cell) {
    // Травоядные едят растения
        if (eatService.eatGrass(this, cell)) {
            System.out.println("🌿 " + this.getClass().getSimpleName() + " съел траву");
        }
    }

    @Override
    public void move(Island island) {
        // Движение травоядных
        MoveService.move(this, island);
    }

} // закрытие abstract class Herbivore

// Оставляем move и reproduce абстрактными,
// чтобы их реализовали конкретные животные
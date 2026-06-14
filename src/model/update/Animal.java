package model.update;

import model.update.AnimalKind;

public abstract class Animal {

    private final AnimalKind animalKind;

    private int x;
    private int y;

    // текущее насыщение
    private double foodKg;


    public AnimalKind getAnimalKind() {
        return animalKind;
    }

    protected Animal(AnimalKind animalKind, int x, int y) {
        this.animalKind = animalKind;
        this.x = x;
        this.y = y;
        this.foodKg = animalKind.foodForFull;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getFoodKg() {
        return foodKg;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void reproduce();
    public abstract void eat(Cell cell);
    public abstract void move(Island island);

    // можете сделать свою реализацию
    public void hungerTick () {
// Каждый такт уменьшаем насыщение
        this.foodKg -= 0.1;  // или другую логику
        if (this.foodKg < 0) {
            this.foodKg = 0;
        }
    }

    public boolean isDead () {
        return foodKg <= 0;
    }

    public void addFood(double amount) {
        this.foodKg += amount;
        // Не больше максимума
        double maxFood = animalKind.foodForFull;
        if (this.foodKg > maxFood) {
            this.foodKg = maxFood;
        }
    }

    public boolean isStarving() {
        return foodKg < animalKind.foodForFull * 0.5;  // голоден, если сытость меньше 50%
    }

}

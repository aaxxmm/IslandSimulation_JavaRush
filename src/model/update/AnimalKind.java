package model.update;

import java.util.concurrent.atomic.AtomicInteger;

public enum AnimalKind {

    WOLF(50, 30, 3, 8, 3),        // + maxOffspring
    SNAKE(15, 30, 1, 3, 10),
    FOX(8, 30, 2, 2, 4),
    BEAR(500, 5, 2, 80, 2),
    EAGLE(6, 20, 3, 1, 2),
    HORSE(400, 20, 4, 60, 1),
    DEER(300, 20, 4, 50, 1),
    RABBIT(2, 150, 2, 0.45, 6),
    MOUSE(0.05, 500, 1, 0.01, 8),
    GOAT(60, 140, 3, 10, 2),
    SHEEP(70, 140, 3, 15, 2),
    BOAR(400, 50, 2, 50, 4),
    BUFFALO(700, 10, 3, 100, 1),
    DUCK(1, 200, 4, 0.15, 4),
    CATERPILLAR(0.01, 1000, 1, 0, 20);

    public final double weight;
    public final int maxAnimals;
    public final int speedAnimal;
    public final double foodForFull;
    public final int maxOffspring;

    // Потокобезопасные счётчики для статистики
    private final AtomicInteger currentCount = new AtomicInteger(0);

    AnimalKind(double weight, int maxAnimals, int speedAnimal, double foodForFull,int maxOffspring) {
        this.weight = weight;
        this.maxAnimals = maxAnimals;
        this.speedAnimal = speedAnimal;
        this.foodForFull = foodForFull;
        this.maxOffspring = maxOffspring;
    }

    public int incrementCount() {
        return currentCount.incrementAndGet();
    }

    public int decrementCount() {
        return currentCount.decrementAndGet();
    }

    public int getCurrentCount() {
        return currentCount.get();
    }

    public void resetCount() {
        currentCount.set(0);
    }

}

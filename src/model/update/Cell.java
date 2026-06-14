package model.update;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class Cell {
    private final int x;
    private final int y;
    private int grass;  // обычная трава (int, не объект)
    private final List<Animal> animals = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();  // для синхронизации

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.grass = 10;  // начальное количество травы
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public int getGrass() {
        lock.lock();
        try {
            return grass;
        } finally {
            lock.unlock();
        }
    }

    public boolean eatGrass() {
        lock.lock();
        try {
            if (grass > 0) {
                grass--;
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    public void growGrass() {
        lock.lock();
        try {
            if (grass < 10) {  // максимум 10 травы
                grass++;
            }
        } finally {
            lock.unlock();
        }
    }

    public List<Animal> getAnimals() {
        lock.lock();
        try {
            return new ArrayList<>(animals);  // возвращаем копию
        } finally {
            lock.unlock();
        }
    }

    public boolean tryAddAnimal(Animal animal) {
        lock.lock();
        try {
            // Проверка на перенаселение по виду
            long sameKind = animals.stream()
                    .filter(a -> a.getAnimalKind() == animal.getAnimalKind())
                    .count();

            if (sameKind >= animal.getAnimalKind().maxAnimals) {
                return false;  // слишком много этого вида
            }

            animals.add(animal);
            animal.setPosition(x, y);
            animal.getAnimalKind().incrementCount();  // увеличиваем счётчик
            return true;
        } finally {
            lock.unlock();
        }
    }

    public boolean removeAnimal(Animal animal) {
        lock.lock();
        try {
            boolean removed = animals.remove(animal);
            if (removed) {
                animal.getAnimalKind().decrementCount();
            }
            return removed;
        } finally {
            lock.unlock();
        }
    }
}

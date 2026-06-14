package service;

import model.update.Animal;
import model.update.Island;

public class MoveService {

    // Статические счётчики для отладки // общий с начала симуляции
    private static int totalMoves = 0;
    private static int successfulMoves = 0;
    private static int stayedMoves = 0;

    private static int movesThisTick = 0;    // за текущий такт
    private static int successfulThisTick = 0;
    private static int stayedThisTick = 0;

    // Статический метод - общий для всех
    public static void move(Animal animal, Island island) {

        int oldX = animal.getX();
        int oldY = animal.getY();

        //int currentX = animal.getX();
       // int currentY = animal.getY();

        // Получаем скорость животного из AnimalKind
        int speed = animal.getAnimalKind().speedAnimal;

        // Случайное направление
        int directionX = (int)(Math.random() * (speed * 2 + 1)) - speed;
        int directionY = (int)(Math.random() * (speed * 2 + 1)) - speed;

        int newX = oldX + directionX;
        int newY = oldY + directionY;

       // int newX = currentX + directionX;
       // int newY = currentY + directionY;

        // Увеличиваем общий счётчик попыток
        totalMoves++;
        movesThisTick++;

        // Пытаемся переместить
        boolean success = island.relocate(animal, newX, newY);

        if (success) {
            successfulMoves++;
            successfulThisTick++;
            if (oldX == newX && oldY == newY) {
                stayedMoves++;
                stayedThisTick++;
            }
            // Успешное перемещение
            //System.out.println("🦊 " + animal.getClass().getSimpleName() +
                   // " переместился с (" + oldX + "," + oldY + ") на (" + newX + "," + newY + ")");
        } else {
            // Не смог переместиться (граница или клетка переполнена)
            //System.out.println("🚫 " + animal.getClass().getSimpleName() +
                  //  " не смог переместиться на (" + newX + "," + newY + ")");
        }    island.relocate(animal, newX, newY);
    }

    // Геттеры для статистики
    public static int getTotalMoves() { return totalMoves; }
    public static int getSuccessfulMoves() { return successfulMoves; }
    public static int getStayedMoves() { return stayedMoves; }

    // Геттеры и сброс для статистики за такт
    public static int getAndResetMovesThisTick() {
        int value = movesThisTick;
        movesThisTick = 0;
        return value;
    }

    public static int getAndResetSuccessfulThisTick() {
        int value = successfulThisTick;
        successfulThisTick = 0;
        return value;
    }

    public static int getAndResetStayedThisTick() {
        int value = stayedThisTick;
        stayedThisTick = 0;
        return value;
    }

    public static void resetAllCounters() {
        totalMoves = 0;
        successfulMoves = 0;
        stayedMoves = 0;
        movesThisTick = 0;
        successfulThisTick = 0;
        stayedThisTick = 0;
    }

}

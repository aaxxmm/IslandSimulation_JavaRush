package service;

import model.update.Animal;
import model.update.AnimalKind;
import model.update.Cell;
import model.update.Island;
import config.SimulationConfig;

import java.util.concurrent.ThreadLocalRandom;

public class ReproduceService {

    private static int totalBorn = 0;  // общий счётчик рождений
    private static int totalDied = 0;

    private static int bornThisTick = 0;   // за текущий такт
    private static int diedThisTick = 0;

    public static void incrementBorn() {
        totalBorn++;
        bornThisTick++;
    }
        //System.out.println("📊 Рождений стало: " + totalBorn);

    public static void incrementDied() {
        totalDied++;
        diedThisTick++;
    }
        //System.out.println("📊 Смертей стало: " + totalDied);

    public static int getTotalDied() { return totalDied; }

    // Геттеры и сброс для статистики за такт
    public static int getAndResetBornThisTick() {
        int value = bornThisTick;
        bornThisTick = 0;
        return value;
    }

    public static int getAndResetDiedThisTick() {
        int value = diedThisTick;
        diedThisTick = 0;
        return value;
    }

    public static void resetCounters() {
        totalBorn = 0;
        totalDied = 0;
        bornThisTick = 0;
        diedThisTick = 0;
    }

    /**
     * Попытка размножения животного в клетке
     * @return true - если размножение успешно, false - если нет
     */
    public boolean tryReproduce(Animal animal, Cell cell, Island island) {
        AnimalKind kind = animal.getAnimalKind();

        if (animal.isStarving()) {  // или проверка foodKg < foodForFull * 0.5
            return false;  // голодное животное не размножается
        }
        // 1. Считаем сколько животных этого вида в клетке
        long sameKindCount = cell.getAnimals().stream()
                .filter(a -> a.getAnimalKind() == kind)
                .count();

        // 2. Проверяем условия для размножения:
        //    - Нужно минимум 2 особи (пара)
        //    - Не больше максимального количества в клетке
        if (sameKindCount < 2) {
            // Нет пары
            return false;
        }

        if (sameKindCount >= kind.maxAnimals) {
            // Клетка переполнена
            return false;
        }

        // 3. Получаем шанс размножения (из конфига или по умолчанию)
        double reproduceChance = getReproduceChance(kind);

        // 4. Кидаем рандом
        if (ThreadLocalRandom.current().nextDouble() < reproduceChance) {
            // 5. Создаём потомка
            Animal baby = createBaby(kind, cell.getX(), cell.getY());

            if (baby != null) {
                // 6. Пытаемся добавить в клетку
                if (cell.tryAddAnimal(baby)) {
                    incrementBorn();  // ← увеличиваем счётчик
                    // Красивый вывод в консоль
                    String babyName = getAnimalDisplayName(kind);
                    //System.out.println("🎉 РОЖДЕНИЕ! +1 " + babyName + " (всего: " + totalBorn + ")");
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Шанс размножения для каждого вида (можно настроить)
     */
    private double getReproduceChance(AnimalKind kind) {
        switch (kind) {
            case RABBIT: return 0.6;      // 60% - кролики быстро размножаются
            case MOUSE: return 0.7;       // 70% - мыши очень быстро
            case WOLF: return 0.3;        // 30% - волки медленнее
            case BEAR: return 0.15;       // 15% - медведи редко
            case DUCK: return 0.5;        // 50%
            case CATERPILLAR: return 0.8; // 80% - гусеницы быстро
            default: return 0.3;          // по умолчанию 30%
        }
    }

    /**
     * Создание нового животного по виду
     */
    private Animal createBaby(AnimalKind kind, int x, int y) {
        switch (kind) {
            case WOLF: return new model.predators.Wolf(x, y);
            case RABBIT: return new model.herbivores.Rabbit(x, y);
            case DEER: return new model.herbivores.Deer(x, y);
            case BEAR: return new model.predators.Bear(x, y);
            case FOX: return new model.predators.Fox(x, y);
            case DUCK: return new model.herbivores.Duck(x, y);
            case MOUSE: return new model.herbivores.Mouse(x, y);
            case SHEEP: return new model.herbivores.Sheep(x, y);
            case GOAT: return new model.herbivores.Goat(x, y);
            case HORSE: return new model.herbivores.Horse(x, y);
            case BOAR: return new model.herbivores.Boar(x, y);
            case BUFFALO: return new model.herbivores.Buffalo(x, y);
            case EAGLE: return new model.predators.Eagle(x, y);
            case SNAKE: return new model.predators.Boa(x, y);
            case CATERPILLAR: return new model.herbivores.Caterpillar(x, y);
            default: return null;
        }
    }

    /**
     * Красивое имя для вывода в консоль
     */
    private String getAnimalDisplayName(AnimalKind kind) {
        switch (kind) {
            case WOLF: return "🐺 Волк";
            case SNAKE: return "🐍 Удав";
            case FOX: return "🦊 Лиса";
            case BEAR: return "🐻 Медведь";
            case EAGLE: return "🦅 Орёл";
            case HORSE: return "🐎 Лошадь";
            case DEER: return "🦌 Олень";
            case RABBIT: return "🐇 Кролик";
            case MOUSE: return "🐁 Мышь";
            case GOAT: return "🐐 Коза";
            case SHEEP: return "🐑 Овца";
            case BOAR: return "🐗 Кабан";
            case BUFFALO: return "🐃 Буйвол";
            case DUCK: return "🦆 Утка";
            case CATERPILLAR: return "🐛 Гусеница";
            default: return kind.name();
        }
    }

    /**
     * Получить общее количество рождений
     */
    public static int getTotalBorn() {
        return totalBorn;
    }

    /**
     * Сбросить счётчик (при перезапуске)
     */
    public static void resetTotalBorn() {
        totalBorn = 0;
    }
}

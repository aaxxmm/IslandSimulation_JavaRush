// все настройки в одном месте

package config;

import model.update.Animal;
import model.herbivores.Deer;
import model.herbivores.Rabbit;
import model.predators.Wolf;
import model.predators.Bear;  // ← ДОБАВЬ ЭТУ СТРОКУ!
import model.update.AnimalKind;

import java.util.Map;
import java.util.EnumMap;

public class SimulationConfig {
    // Размеры острова по умолчанию
    private static int islandWidth = 100;
    private static int islandHeight = 20;
    // Временные параметры (в секундах)
    private static int tickDurationSec = 1; // длительность такта (сек)
    private static int simulationDurationSec = 60;
    private static int maxTicks = 0;  // 0 = без лимита
    private static boolean stopWhenAllDead = true;

    public static final int PLANT_GROW_INTERVAL_SEC = 2;
    public static final int STATS_INTERVAL_SEC = 5;

    //араметры клетки
    public static final int MAX_PLANTS_PER_CELL = 10;
    public static final int START_GRASS_PER_CELL = 5;

    // вероятные передвиженгия
    public static final double DEFAULT_MOVE_PROBABILITY = 0.8;
    public static final EnumMap<AnimalKind, Double> MOVE_PROBABILITY = new EnumMap<>(AnimalKind.class);

    //количество детенышей
    public static final EnumMap<AnimalKind, Integer> OFFSPRING_COUNT = new EnumMap<>(AnimalKind.class);

    // Количество животных на старте
    private static final EnumMap<AnimalKind, Integer> initialAnimals = new EnumMap<>(AnimalKind.class);

    // ========== УСЛОВИЯ ОСТАНОВКИ ==========
    public static final boolean STOP_WHEN_ALL_ANIMALS_DEAD = true;
    public static final int MAX_SIMULATION_SEC = 60;

    // ========== ПАРАМЕТРЫ ГОЛОДА ==========
    public static final double HUNGER_TICK_REDUCTION = 0.1;

    public static final boolean DEBUG_EAT = false;  // false - отключаем сообщения о еде

    // ========== ПАРАМЕТРЫ МНОГОПОТОЧНОСТИ ==========
    public static final int SCHEDULED_POOL_SIZE = 3;
    public static final int ANIMAL_POOL_SIZE = 10;

    // Геттеры
    public static int getIslandWidth() { return islandWidth; }
    public static int getIslandHeight() { return islandHeight; }
    public static int getTickDurationSec() { return tickDurationSec; }
    public static int getPlantGrowIntervalSec() { return PLANT_GROW_INTERVAL_SEC; }
    public static int getStatsIntervalSec() { return STATS_INTERVAL_SEC; }
    public static int getMaxPlantsPerCell() { return MAX_PLANTS_PER_CELL; }
    public static int getStartGrassPerCell() { return START_GRASS_PER_CELL; }
    public static double getDefaultMoveProbability() { return DEFAULT_MOVE_PROBABILITY; }
    public static double getMoveProbability(AnimalKind kind) { return MOVE_PROBABILITY.getOrDefault(kind, DEFAULT_MOVE_PROBABILITY); }
    public static int getOffspringCount(AnimalKind kind) { return OFFSPRING_COUNT.getOrDefault(kind, 2); }
    public static int getInitialAnimalCount(AnimalKind kind) { return initialAnimals.getOrDefault(kind, 0); }
    public static boolean isStopWhenAllAnimalsDead() { return STOP_WHEN_ALL_ANIMALS_DEAD; }
    public static int getMaxSimulationSec() { return MAX_SIMULATION_SEC; }
    public static double getHungerTickReduction() { return HUNGER_TICK_REDUCTION; }
    public static int getScheduledPoolSize() { return SCHEDULED_POOL_SIZE; }
    public static int getAnimalPoolSize() { return ANIMAL_POOL_SIZE; }

    public static Map<AnimalKind, Integer> getInitialAnimals() {
        return new EnumMap<>(initialAnimals);
    }

    public static int getMaxTicks() {
        return maxTicks;
    }

    public static boolean isStopWhenAllDead() {
        return stopWhenAllDead;
    }

    public static int getSimulationDurationSec() {
        return simulationDurationSec;
    }

    // Сеттеры для динамической настройки
    public static void setIslandSize(int width, int height) {
        islandWidth = width;
        islandHeight = height;
    }

    public static void setTickDuration(int seconds) {
        tickDurationSec = seconds;
    }

    public static void setSimulationDuration(int seconds) {
        simulationDurationSec = seconds;
    }

    public static void setMaxTicks(int ticks) {
        maxTicks = ticks;
    }

    public static void setStopWhenAllDead(boolean value) {
        stopWhenAllDead = value;
    }

    public static void setInitialAnimals(Map<AnimalKind, Integer> animals) {
        initialAnimals.clear();
        initialAnimals.putAll(animals);
    }

    public static void addInitialAnimal(AnimalKind kind, int count) {
        initialAnimals.put(kind, count);
    }

    // Параметры по умолчанию (если не используется SetupWizard)
    static {
        // Заполняем начальными значениями по умолчанию
        // Вероятности передвижения
        MOVE_PROBABILITY.put(AnimalKind.WOLF, 0.9);
        MOVE_PROBABILITY.put(AnimalKind.RABBIT, 0.95);
        MOVE_PROBABILITY.put(AnimalKind.BEAR, 0.6);
        MOVE_PROBABILITY.put(AnimalKind.SNAKE, 0.5);
        MOVE_PROBABILITY.put(AnimalKind.DUCK, 0.8);
        MOVE_PROBABILITY.put(AnimalKind.CATERPILLAR, 0.3);
        // Количество детенышей
        OFFSPRING_COUNT.put(AnimalKind.WOLF, 3);
        OFFSPRING_COUNT.put(AnimalKind.RABBIT, 6);
        OFFSPRING_COUNT.put(AnimalKind.BEAR, 2);
        OFFSPRING_COUNT.put(AnimalKind.DUCK, 4);
        OFFSPRING_COUNT.put(AnimalKind.MOUSE, 8);
        OFFSPRING_COUNT.put(AnimalKind.DEER, 1);
        OFFSPRING_COUNT.put(AnimalKind.HORSE, 1);
        OFFSPRING_COUNT.put(AnimalKind.SHEEP, 2);
        OFFSPRING_COUNT.put(AnimalKind.GOAT, 2);
        OFFSPRING_COUNT.put(AnimalKind.BOAR, 4);
        OFFSPRING_COUNT.put(AnimalKind.BUFFALO, 1);
        OFFSPRING_COUNT.put(AnimalKind.FOX, 4);
        OFFSPRING_COUNT.put(AnimalKind.EAGLE, 2);
        OFFSPRING_COUNT.put(AnimalKind.SNAKE, 10);
        OFFSPRING_COUNT.put(AnimalKind.CATERPILLAR, 20);

        // Животные на старте (значения по умолчанию)
        initialAnimals.put(AnimalKind.WOLF, 5);
        initialAnimals.put(AnimalKind.RABBIT, 20);
        initialAnimals.put(AnimalKind.DEER, 10);
        initialAnimals.put(AnimalKind.BEAR, 3);
        initialAnimals.put(AnimalKind.FOX, 8);
        initialAnimals.put(AnimalKind.DUCK, 15);
        initialAnimals.put(AnimalKind.MOUSE, 30);
        initialAnimals.put(AnimalKind.HORSE, 5);
        initialAnimals.put(AnimalKind.SHEEP, 10);
        initialAnimals.put(AnimalKind.GOAT, 8);
        initialAnimals.put(AnimalKind.BOAR, 4);
        initialAnimals.put(AnimalKind.BUFFALO, 2);
        initialAnimals.put(AnimalKind.EAGLE, 4);
        initialAnimals.put(AnimalKind.SNAKE, 6);
        initialAnimals.put(AnimalKind.CATERPILLAR, 50);
    }
}
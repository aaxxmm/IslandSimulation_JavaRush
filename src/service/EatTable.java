package service;

import model.update.AnimalKind;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class EatTable {

    // Таблица вероятностей: кто кого может съесть (в процентах)
    private static final EnumMap<AnimalKind, EnumMap<AnimalKind, Integer>> EAT_PROBABILITY = new EnumMap<>(AnimalKind.class);

    static {
        // Инициализация таблицы (по твоим данным)

        // ХИЩНИКИ
        addPredator(AnimalKind.WOLF, Map.of(
                AnimalKind.HORSE, 10,
                AnimalKind.DEER, 15,
                AnimalKind.RABBIT, 60,
                AnimalKind.MOUSE, 80,
                AnimalKind.GOAT, 60,
                AnimalKind.SHEEP, 70,
                AnimalKind.BOAR, 15,
                AnimalKind.BUFFALO, 10,
                AnimalKind.DUCK, 40
        ));

        addPredator(AnimalKind.SNAKE, Map.of(
                AnimalKind.RABBIT, 20,
                AnimalKind.MOUSE, 40,
                AnimalKind.DUCK, 10
        ));

        addPredator(AnimalKind.FOX, Map.of(
                AnimalKind.RABBIT, 70,
                AnimalKind.MOUSE, 90,
                AnimalKind.DUCK, 60,
                AnimalKind.CATERPILLAR, 40
        ));

        addPredator(AnimalKind.BEAR, Map.of(
                AnimalKind.SNAKE, 80,
                AnimalKind.HORSE, 40,
                AnimalKind.DEER, 80,
                AnimalKind.RABBIT, 80,
                AnimalKind.MOUSE, 90,
                AnimalKind.GOAT, 70,
                AnimalKind.SHEEP, 70,
                AnimalKind.BOAR, 50,
                AnimalKind.BUFFALO, 20,
                AnimalKind.DUCK, 10
        ));

        addPredator(AnimalKind.EAGLE, Map.of(
                AnimalKind.FOX, 10,
                AnimalKind.RABBIT, 90,
                AnimalKind.MOUSE, 90,
                AnimalKind.DUCK, 80
        ));

        // ТРАВОЯДНЫЕ (едят траву 100%)
        // Растения - отдельная логика

        // Всеядные
        addPredator(AnimalKind.DUCK, Map.of(
                AnimalKind.CATERPILLAR, 90
        ));

        addPredator(AnimalKind.BOAR, Map.of(
                AnimalKind.MOUSE, 50,
                AnimalKind.CATERPILLAR, 90
        ));
    }

    private static void addPredator(AnimalKind predator, Map<AnimalKind, Integer> preyMap) {
        EnumMap<AnimalKind, Integer> map = new EnumMap<>(AnimalKind.class);
        map.putAll(preyMap);
        EAT_PROBABILITY.put(predator, map);
    }

    /**
     * Проверяет, может ли хищник съесть жертву
     * @return true если может съесть
     */
    public static boolean canEat(AnimalKind predator, AnimalKind prey) {
        EnumMap<AnimalKind, Integer> preyMap = EAT_PROBABILITY.get(predator);
        return preyMap != null && preyMap.containsKey(prey);
    }

    /**
     * Возвращает вероятность съедания (0-100)
     */
    public static int getEatProbability(AnimalKind predator, AnimalKind prey) {
        EnumMap<AnimalKind, Integer> preyMap = EAT_PROBABILITY.get(predator);
        if (preyMap == null) return 0;
        return preyMap.getOrDefault(prey, 0);
    }

    /**
     * Многопоточный Random - проверяет, съедена ли жертва
     */
    public static boolean isEaten(AnimalKind predator, AnimalKind prey) {
        int probability = getEatProbability(predator, prey);
        if (probability <= 0) return false;

        // ThreadLocalRandom - потокобезопасный Random
        int random = ThreadLocalRandom.current().nextInt(100);
        return random < probability;
    }

    /**
     * Травоядные едят траву с вероятностью 100%
     */
    public static boolean canEatGrass(AnimalKind herbivore) {
        // Все травоядные и всеядные могут есть траву
        return herbivore == AnimalKind.HORSE ||
                herbivore == AnimalKind.DEER ||
                herbivore == AnimalKind.RABBIT ||
                herbivore == AnimalKind.MOUSE ||
                herbivore == AnimalKind.GOAT ||
                herbivore == AnimalKind.SHEEP ||
                herbivore == AnimalKind.BOAR ||
                herbivore == AnimalKind.BUFFALO ||
                herbivore == AnimalKind.DUCK ||
                herbivore == AnimalKind.CATERPILLAR ||
                herbivore == AnimalKind.BEAR;  // медведь всеядный
    }
}

// сбор статистики
package service;

import model.update.Island;
import model.update.Cell;
import model.update.Animal;
import model.update.AnimalKind;

import java.util.*;
import java.util.stream.Collectors;

public class StatisticsService {
    private final Island island;
    private int tickCounter = 0;

    public StatisticsService(Island island) {
        this.island = island;
    }

    public void printStats() {
        tickCounter++;

        // Собираем статистику
        int totalAnimals = 0;
        int predatorsCount = 0;
        int herbivoresCount = 0;
        int totalGrass = 0;
        int overcrowdedCells = 0;

        // Проходим по всем клеткам острова
        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {
                Cell cell = island.getCell(x, y);

                // Считаем животных
                int animalsInCell = cell.getAnimals().size();
                totalAnimals += animalsInCell;

                // Считаем хищников и травоядных
                for (Animal animal : cell.getAnimals()) {
                    if (isPredator(animal.getAnimalKind())) {
                        predatorsCount++;
                    } else {
                        herbivoresCount++;
                    }
                }

                // Считаем растения
                totalGrass += cell.getGrass();

                // Проверяем перенаселение (например, > 20 животных в клетке)
                if (animalsInCell > 20) {
                    overcrowdedCells++;
                }
            }
        }

        // Выводим статистику
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("📊 ТАКТ #" + tickCounter);
        System.out.println("═══════════════════════════════════════");
        System.out.println("🐾 Животных всего: " + totalAnimals);
        System.out.println("  🐺 Хищников: " + predatorsCount);
        System.out.println("  🐇 Травоядных: " + herbivoresCount);
        System.out.println("🌿 Травы всего: " + totalGrass);
        System.out.println("⚠️ Клеток с перенаселением: " + overcrowdedCells);
        System.out.println("═══════════════════════════════════════");
        // Статистика за всё время
        System.out.println("\n📊 ОБЩАЯ СТАТИСТИКА:");
        System.out.println("  🐣 Родилось всего: " + ReproduceService.getTotalBorn());
        System.out.println("  💀 Умерло всего: " + ReproduceService.getTotalDied());
        System.out.println("  🏃 Всего перемещений: " + MoveService.getTotalMoves());
        System.out.println("═══════════════════════════════════════");
// Статистика ЗА ТЕКУЩИЙ ТАКТ
        System.out.println("\n📊 ЗА ПОСЛЕДНИЙ ТАКТ:");
        System.out.println("  🐣 Родилось: " + ReproduceService.getAndResetBornThisTick());
        System.out.println("  💀 Умерло: " + ReproduceService.getAndResetDiedThisTick());
        System.out.println("  🏃 Перемещений: " + MoveService.getAndResetMovesThisTick());
        System.out.println("  ✅ Успешно: " + MoveService.getAndResetSuccessfulThisTick());
        System.out.println("  🧍‍♂️ Остались: " + MoveService.getAndResetStayedThisTick());
        System.out.println("═══════════════════════════════════════");

        printMostPopularSpecies();
    }

    private boolean isPredator(AnimalKind kind) {
        return kind == AnimalKind.WOLF || kind == AnimalKind.SNAKE ||
                kind == AnimalKind.FOX || kind == AnimalKind.BEAR ||
                kind == AnimalKind.EAGLE;
    }

    private void printMostPopularSpecies() {
        Map<String, Integer> speciesCount = new HashMap<>();

        // Считаем количество каждого вида
        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {
                for (Animal animal : island.getCell(x, y).getAnimals()) {
                    String name = animal.getAnimalKind().name();
                    speciesCount.put(name, speciesCount.getOrDefault(name, 0) + 1);
                }
            }
        }

        // Сортируем и берём топ-3
        List<Map.Entry<String, Integer>> sorted = speciesCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toList());

        if (!sorted.isEmpty()) {
            System.out.println("\n🏆 САМЫЕ РАСПРОСТРАНЁННЫЕ ВИДЫ:");
            for (Map.Entry<String, Integer> entry : sorted) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " шт.");
            }
        }

    }
}
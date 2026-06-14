package config;

import model.update.AnimalKind;
import java.util.*;

public class SetupWizard {

    private static final Scanner scanner = new Scanner(System.in);

    public static void runSetup() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     НАСТРОЙКА СИМУЛЯЦИИ ОСТРОВА      ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // 1. Размеры острова
        System.out.println("📏 РАЗМЕР ОСТРОВА:");
        int width = getIntInput("  Ширина (по умолчанию 100): ", 1, 500, 100);
        int height = getIntInput("  Высота (по умолчанию 20): ", 1, 500, 20);
        SimulationConfig.setIslandSize(width, height);

        // 2. Временные параметры
        System.out.println("\n⏰ ВРЕМЕННЫЕ ПАРАМЕТРЫ:");
        int tickSec = getIntInput("  Длительность такта (сек, по умолч. 1): ", 1, 60, 1);
        int durationSec = getIntInput("  Общая длительность (сек, по умолч. 60): ", 10, 3600, 60);
        SimulationConfig.setTickDuration(tickSec);
        SimulationConfig.setSimulationDuration(durationSec);

        // 3. Выбор видов животных
        System.out.println("\n🦁 ВЫБОР ВИДОВ ЖИВОТНЫХ:");
        List<AnimalKind> selectedAnimals = selectAnimals();

        // 4. Количество животных каждого вида
        System.out.println("\n📊 КОЛИЧЕСТВО ЖИВОТНЫХ:");
        Map<AnimalKind, Integer> animalCounts = new HashMap<>();
        for (AnimalKind kind : selectedAnimals) {
            String displayName = getAnimalDisplayName(kind);
            int count = getIntInput("  " + displayName + ": ", 0, 1000, 5);
            if (count > 0) {
                animalCounts.put(kind, count);
            }
        }
        SimulationConfig.setInitialAnimals(animalCounts);

        // 5. Количество тактов (можно ограничить)
        System.out.println("\n🔄 ПАРАМЕТРЫ СИМУЛЯЦИИ:");
        int maxTicks = getIntInput("  Максимальное количество тактов (0 = без лимита (максимальное время работы всей симуляции ): ", 0, 10000, 0);
        SimulationConfig.setMaxTicks(maxTicks);

        // Показать итоговую конфигурацию
        printSummary(width, height, tickSec, durationSec, selectedAnimals, animalCounts, maxTicks);
    }

    private static List<AnimalKind> selectAnimals() {
        List<AnimalKind> allAnimals = Arrays.asList(AnimalKind.values());
        List<AnimalKind> selected = new ArrayList<>();

        System.out.println("\n  Доступные виды животных:");
        System.out.println("  ┌─────────────────────────────────────────┐");

        // Показываем всех животных с номерами
        for (int i = 0; i < allAnimals.size(); i++) {
            AnimalKind kind = allAnimals.get(i);
            String displayName = getAnimalDisplayName(kind);
            System.out.printf("  │ %2d. %-20s │%n", i + 1, displayName);
        }
        System.out.println("  └─────────────────────────────────────────┘");

        System.out.print("\n  Введите номера видов через запятую (например: 2,5,8): ");
        String input = scanner.nextLine();

        String[] numbers = input.split(",");
        for (String num : numbers) {
            try {
                int index = Integer.parseInt(num.trim()) - 1;
                if (index >= 0 && index < allAnimals.size()) {
                    selected.add(allAnimals.get(index));
                }
            } catch (NumberFormatException e) {
                // игнорируем
            }
        }

        // Если ничего не выбрано - берём всех
        if (selected.isEmpty()) {
            System.out.println("  → Выбраны все виды");
            selected.addAll(allAnimals);
        }

        return selected;
    }

    private static int getIntInput(String prompt, int min, int max, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                return defaultValue;
            }

            try {
                int value = Integer.parseInt(input.trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  Ошибка! Введите число от %d до %d\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Ошибка! Введите целое число");
            }
        }
    }

    private static String getAnimalDisplayName(AnimalKind kind) {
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

    private static void printSummary(int width, int height, int tickSec, int durationSec,
                                     List<AnimalKind> selected, Map<AnimalKind, Integer> counts, int maxTicks) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       НАСТРОЙКИ СОХРАНЕНЫ            ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("  📐 Остров: " + width + " x " + height);
        System.out.println("  ⏱️  Такт: " + tickSec + " сек");
        System.out.println("  ⏰ Длительность: " + durationSec + " сек");
        if (maxTicks > 0) {
            System.out.println("  🔄 Макс. тактов: " + maxTicks);
        }
        System.out.println("\n  🦁 Выбрано видов: " + selected.size());
        System.out.println("  📊 Количество животных:");
        for (Map.Entry<AnimalKind, Integer> entry : counts.entrySet()) {
            System.out.println("     " + getAnimalDisplayName(entry.getKey()) + ": " + entry.getValue());
        }
        System.out.println();
    }
}


import config.SetupWizard;
import config.SimulationConfig;
import model.update.Island;
import model.update.Animal;
import model.update.Cell;
import model.update.AnimalKind;
import service.PlantGrowthService;
import service.ReproduceService;
import service.StatisticsService;

import java.util.Map;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    private static ScheduledExecutorService scheduledPool;
    private static ExecutorService animalPool;
    private static Island island;
    private static PlantGrowthService plantGrowthService;
    private static StatisticsService statisticsService;
    private static ReproduceService reproduceService;
    private static int tickCounter = 0;
    private static boolean isRunning = true;

    public static void main(String[] args) {
        // Запускаем мастер настройки
        SetupWizard.runSetup();

        System.out.println("=== ЗАПУСК СИМУЛЯЦИИ ОСТРОВА ===\n");

        // Создаём остров с параметрами из конфига
        island = new Island(SimulationConfig.getIslandWidth(),
                SimulationConfig.getIslandHeight());

        // Создаём сервисы
        plantGrowthService = new PlantGrowthService(island);
        statisticsService = new StatisticsService(island);
        reproduceService = new ReproduceService();

        // Добавляем животных согласно конфигу
        addInitialAnimals();

        // Создаём пулы потоков
        scheduledPool = Executors.newScheduledThreadPool(3);
        animalPool = Executors.newFixedThreadPool(10);

        // Запускаем задачи
        scheduledPool.scheduleAtFixedRate(() -> {
            plantGrowthService.growAllPlants();
        }, 0, SimulationConfig.PLANT_GROW_INTERVAL_SEC, TimeUnit.SECONDS);

        scheduledPool.scheduleAtFixedRate(() -> {
            if (!isRunning) return;

            tickCounter++;

            // Проверка условия остановки по количеству тактов
            int maxTicks = SimulationConfig.getMaxTicks();
            if (maxTicks > 0 && tickCounter >= maxTicks) {
                System.out.println("\n⏹️ Достигнуто максимальное количество тактов (" + maxTicks + ")");
                shutdown();
                return;
            }

            List<Animal> currentAnimals = island.getAllAnimals();

            // Проверка условия остановки - все животные умерли
            if (SimulationConfig.isStopWhenAllAnimalsDead() && currentAnimals.isEmpty()) {
                System.out.println("\n💀 ВСЕ ЖИВОТНЫЕ ПОГИБЛИ! СИМУЛЯЦИЯ ОСТАНОВЛЕНА 💀");
                shutdown();
                return;
            }
            // цикл жизнедеятельности
            for (Animal animal : currentAnimals) {
                animalPool.submit(() -> {
                    try {
                        Cell currentCell = island.getCell(animal.getX(), animal.getY());
                        // 1. Питание
                        animal.eat(currentCell);
                        // 2. Движение
                        animal.move(island);
                        // 3. Голод
                        animal.hungerTick();
                        // Проверка на смерть
                        if (animal.isDead()) {
                            currentCell.removeAnimal(animal);
                            ReproduceService.incrementDied();  // ← увеличиваем счётчик
                            //System.out.println("💀 " + animal.getAnimalKind() + " умер от голода");
                        } else {
                            reproduceService.tryReproduce(animal, currentCell, island);
                        }
                    } catch (Exception e) {
                        System.err.println("Ошибка: " + e.getMessage());
                    }
                });
            }
        }, 0, SimulationConfig.getTickDurationSec(), TimeUnit.SECONDS);

        scheduledPool.scheduleAtFixedRate(() -> {
            statisticsService.printStats();
            island.renderIsland();
        }, 0, SimulationConfig.getStatsIntervalSec(), TimeUnit.SECONDS);

        // Остановка по времени
        scheduledPool.schedule(() -> {
            if (isRunning) {
                System.out.println("\n⏰ Время симуляции истекло");
                shutdown();
            }
        }, SimulationConfig.getMaxSimulationSec(), TimeUnit.SECONDS);

        System.out.println("Симуляция запущена!");
    }

    private static void addInitialAnimals() {
        Map<AnimalKind, Integer> initialAnimals = SimulationConfig.getInitialAnimals();

        for (Map.Entry<AnimalKind, Integer> entry : initialAnimals.entrySet()) {
            AnimalKind kind = entry.getKey();
            int count = entry.getValue();

            for (int i = 0; i < count; i++) {
                int x = (int)(Math.random() * island.getWidth());
                int y = (int)(Math.random() * island.getHeight());

                Animal animal = createAnimal(kind, x, y);
                if (animal != null) {
                    island.getCell(x, y).tryAddAnimal(animal);
                }
            }
            System.out.println("✅ Добавлено " + count + " " + getAnimalName(kind));
        }
    }

    private static Animal createAnimal(AnimalKind kind, int x, int y) {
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

    private static String getAnimalName(AnimalKind kind) {
        switch (kind) {
            case WOLF: return "🐺 волков";
            case RABBIT: return "🐇 кроликов";
            case DEER: return "🦌 оленей";
            case BEAR: return "🐻 медведей";
            case FOX: return "🦊 лис";
            case DUCK: return "🦆 уток";
            case MOUSE: return "🐁 мышей";
            case SHEEP: return "🐑 овец";
            case GOAT: return "🐐 коз";
            case HORSE: return "🐎 лошадей";
            case BOAR: return "🐗 кабанов";
            case BUFFALO: return "🐃 буйволов";
            case EAGLE: return "🦅 орлов";
            case SNAKE: return "🐍 удавов";
            case CATERPILLAR: return "🐛 гусениц";
            default: return kind.name().toLowerCase();
        }
    }

    private static void shutdown() {
        isRunning = false;
        scheduledPool.shutdown();
        animalPool.shutdown();
        System.out.println("Все потоки остановлены.");
        System.exit(0);
    }
}
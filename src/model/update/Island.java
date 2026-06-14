package model.update;

import java.util.ArrayList;
import java.util.List;

public class Island {
    private final int width;
    private final int height;
    private final Cell[][] cells;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Cell getCell(int x, int y) {
        return cells[x][y];
    }


    public synchronized boolean relocate(Animal animal, int newX, int newY) {
        // 1. Проверяем, находимся ли мы внтури нашего острова. От текущей позиции
        // 2. Проверка на количество видов данного животного на клетке. Вызов tryAdd
        // 3. Удалить животное со старой клетки (В случае успеха передвижения)

        // 1. Проверяем границы
        if (newX < 0 || newX >= width || newY < 0 || newY >= height) {
            return false; // за границей
        }

        // 2. Получаем новую клетку
        Cell newCell = cells[newX][newY];

        // 3. Пробуем добавить животное в новую клетку
        if (newCell.tryAddAnimal(animal)) {
            // 4. Удаляем со старой клетки
            Cell oldCell = cells[animal.getX()][animal.getY()];
            oldCell.removeAnimal(animal);

            // 5. Обновляем позицию животного
            animal.setPosition(newX, newY);
            return true; //  перемещение успешно

        }
        return false; //  не удалось переместить
    }

    public List<Animal> getAllAnimals() {
        List<Animal> all = new ArrayList<>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                all.addAll(cells[i][j].getAnimals());
            }
        }
        return all;
    }

    private String getAnimalSymbol(Animal animal) {
        AnimalKind kind = animal.getAnimalKind();
        switch (kind) {
            case WOLF: return "🐺";
            case SNAKE: return "🐍";
            case FOX: return "🦊";
            case BEAR: return "🐻";
            case EAGLE: return "🦅";
            case HORSE: return "🐎";
            case DEER: return "🦌";
            case RABBIT: return "🐇";
            case MOUSE: return "🐁";
            case GOAT: return "🐐";
            case SHEEP: return "🐑";
            case BOAR: return "🐗";
            case BUFFALO: return "🐃";
            case DUCK: return "🦆";
            case CATERPILLAR: return "🐛";
            default: return "❓";
        }
    }

    public void renderIsland() {
        System.out.println("\n=== КАРТА ОСТРОВА ===\n");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Cell cell = cells[x][y];
                List<Animal> animals = cell.getAnimals();
                if (!animals.isEmpty()) {
                    // Показываем первого животного в клетке
                    System.out.print(getAnimalSymbol(animals.get(0)) + " ");
                } else if (cell.getGrass() > 0) {
                    System.out.print("🌿 ");
                } else {
                    System.out.print("⬜ ");
                }
            }
            System.out.println();
        }
        System.out.println("\n===================\n");
    }



} // закрытие class Island

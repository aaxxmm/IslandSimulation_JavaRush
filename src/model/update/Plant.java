package model.update;

public class Plant {
    // минимальное значение
    // максимальное

    private int minGrass = 0;
    private int maxGrass = 10;
    private int currentGrass;

    public Plant() {
        this.currentGrass = (int)(Math.random() * maxGrass) + minGrass;
    }

    public Plant(int minGrass, int maxGrass) {
        this.minGrass = minGrass;
        this.maxGrass = maxGrass;
        this.currentGrass = (int)(Math.random() * maxGrass) + minGrass;
    }

    public int getCurrentGrass() {
        return currentGrass;
    }

    public void grow() {
        if (currentGrass < maxGrass) {
            currentGrass++;
        }
    }

    public boolean eat() {
        if (currentGrass > 0) {
            currentGrass--;
            return true;
        }
        return false;
    }

} // акрытие class Plant

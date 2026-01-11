package study.kireeva.autotesting.task1;

public abstract class Animal {

    private String name;
    private static int animalCount = 0;

    public abstract void run(int distance);

    public abstract void swim(int distance);

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

}

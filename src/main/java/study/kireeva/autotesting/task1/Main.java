package study.kireeva.autotesting.task1;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Dog dogLuna = new Dog("Луна");
        Dog dogRoxi = new Dog("Рокси");

        Cat catClancy = new Cat("Клансу");
        Cat catTyler = new Cat("Тайлер");
        Cat catJosh = new Cat("Джош");

        System.out.println("═".repeat(30));
        dogLuna.run(300);
        dogRoxi.run(600);
        dogRoxi.swim(5);
        dogLuna.swim(15);

        catClancy.run(150);
        catTyler.swim(1);
        catJosh.run(201);
        System.out.println("═".repeat(30));

        System.out.println("Количество животных: " + Animal.getAnimalCount());

        Bowl bowl = new Bowl(100);

        Cat[] cats = {catClancy, catTyler, catJosh};

        Random rand = new Random();
        for (Cat cat : cats) {
            cat.setBellyful(rand.nextInt(100));
        }

        System.out.println("═".repeat(30));
        feedingCats(cats, bowl);

        bowl.addFood(50);

        System.out.println("═".repeat(30));
        feedingCats(cats, bowl);
    }

    private static void feedingCats(Cat[] cats, Bowl bowl) {

        for (Cat cat : cats) {
            System.out.println("Еда в миске " + bowl.getFullness());
            System.out.println("Котику нужно " + cat.getBellyful());
            cat.eat(bowl);
            System.out.println("─".repeat(30));
        }
    }

}
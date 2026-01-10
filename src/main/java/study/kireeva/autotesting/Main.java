package study.kireeva.autotesting;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", LocalDate.of(2025, 2, 1),"Samsung Corp.", "Korea", 5599D, true);
        productsArray[1] = new Product("iPhone 17 Pro Max", LocalDate.of(2025, 3, 10), "Apple Inc.", "USA", 6299.99, false);
        productsArray[2] = new Product("Xiaomi 15 Ultra", LocalDate.of(2025, 1, 20), "Xiaomi Corporation", "China", 4299.0, true);
        productsArray[3] = new Product("Google Pixel 9 Pro", LocalDate.of(2025, 4, 5), "Google LLC", "USA", 4999.50, false);
        productsArray[4] = new Product("Sony Xperia 1 VII", LocalDate.of(2025, 2, 28), "Sony Group Corporation", "Japan", 5199.0, true);

        for (Product product : productsArray) {
            System.out.println("═".repeat(30));
            product.Info();
        }

         System.out.println("═".repeat(30));

        Park park = new Park("Disney");

        park.addAttraction(
                "Roller coaster",
                LocalTime.of(10, 0),
                LocalTime.of(20, 0),
                450.0
        );

        park.addAttraction(
                "Ferris wheel",
                LocalTime.of(9, 30),
                LocalTime.of(21, 0),
                300.0
        );

        park.addAttraction(
                "Haunted House",
                LocalTime.of(11, 0),
                LocalTime.of(22, 0),
                350.5
        );

        park.Info();
        for (Park.Attraction attraction : park.getAttractions()) {
            attraction.Info();
        }
    }
}
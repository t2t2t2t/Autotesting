package study.kireeva.autotesting;

import java.time.LocalDate;

public class Product {
    private String name;
    private LocalDate date;
    private String producer;
    private String countryOfOrigin;
    private Double price;
    private Boolean isReserved;

    public Product(String name, LocalDate date, String producer, String countryOfOrigin, Double price, Boolean isReserved) {
        this.name = name;
        this.date = date;
        this.producer = producer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void Info() {
        System.out.println("Name: " + name);
        System.out.println("Date: " + date);
        System.out.println("Producer: " + producer);
        System.out.println("Country Of Origin: " + countryOfOrigin);
        System.out.println("Price: " + price);
        System.out.println("Is reserved: " + isReserved);
    }
}

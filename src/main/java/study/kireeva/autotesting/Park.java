package study.kireeva.autotesting;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Park {
    private String name;
    List<Attraction> attractions=new ArrayList<>();

    public class Attraction{
        private String name;
        private LocalTime openTime;
        private LocalTime closeTime;
        private Double price;

        public Attraction(String name, LocalTime openTime, LocalTime closeTime, Double price) {
            this.name = name;
            this.openTime = openTime;
            this.closeTime = closeTime;
            this.price = price;
        }

        public void Info(){
            System.out.println("Name: " + name + " Open: " + openTime + " Close: " + closeTime + " Price: " + price);
        }
    }

    public Park(String name) {
        this.name = name;
    }

    public void addAttraction(String name, LocalTime openTime, LocalTime closeTime, double price) {
        attractions.add(new Attraction(name, openTime, closeTime, price));
    }

    public List<Attraction> getAttractions() {
        return attractions;
    }

    public void Info(){
        System.out.println("Name: " + name);
    }
}

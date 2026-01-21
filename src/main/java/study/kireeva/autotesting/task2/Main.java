package study.kireeva.autotesting.task2;

public class Main {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();

        book.add("Иванов", "88001111111");
        book.add("Петров", "88002222222");
        book.add("Иванов", "88003333333");

        book.printPhones("Иванов");
        book.printPhones("Петров");
        book.printPhones("Сидоров");
    }
}

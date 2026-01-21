package study.kireeva.autotesting.task2;

import java.util.*;

public class PhoneBook {

    private Map<String, List<String>> phoneBook = new HashMap<>();

    public void add(String surname, String phoneNumber) {
        phoneBook.computeIfAbsent(surname, k -> new ArrayList<>()).add(phoneNumber);
    }

    public List<String> get(String surname) {
        return phoneBook.getOrDefault(surname, Collections.emptyList());
    }

    public void printPhones(String surname) {
        List<String> phones = get(surname);
        if (phones.isEmpty()) {
            System.out.println("Нет записей для " + surname);
        } else {
            System.out.println("Телефон(ы) " + surname + " " + phones);
        }
    }
}

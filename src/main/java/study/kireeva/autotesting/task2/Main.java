package study.kireeva.autotesting.task2;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5, "Красный", "Чёрный"),
                new Rectangle(4, 6, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Зелёный", "Серый")
        };

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}

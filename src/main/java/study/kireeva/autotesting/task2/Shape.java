package study.kireeva.autotesting.task2;

public interface Shape {

    double getArea();

    String getFillColor();

    String getBorderColor();

    default double getPerimeter() {
        return 0.0;
    }

    default void printInfo() {
        System.out.println("Фигура: " + this.getClass().getSimpleName());
        System.out.println("Периметр: " + Math.round(getPerimeter() * 100.0) / 100.0);
        System.out.println("Площадь: " + Math.round(getArea() * 100.0) / 100.0);
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println("═".repeat(30));
    }

}





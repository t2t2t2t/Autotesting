package study.kireeva.autotesting.task2;

public class Rectangle implements Shape {

    private final double widthSide;
    private final double heightSide;
    private final String fillColor;
    private final String borderColor;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        this.widthSide = width;
        this.heightSide = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }


    @Override
    public double getArea() {
        return widthSide * heightSide;
    }

    @Override
    public double getPerimeter() {
        return 2 * (widthSide + heightSide);
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}

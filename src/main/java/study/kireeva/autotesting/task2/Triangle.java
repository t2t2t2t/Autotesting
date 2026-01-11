package study.kireeva.autotesting.task2;

public class Triangle implements Shape {

    private final double aSide, bSide, cSide;
    private final String fillColor;
    private final String borderColor;

    public Triangle(double aSide, double bSide, double cSide, String fillColor, String borderColor) {
        this.aSide = aSide;
        this.bSide = bSide;
        this.cSide = cSide;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - aSide) * (p - bSide) * (p - cSide));
    }

    @Override
    public double getPerimeter() {
        return aSide + bSide + cSide;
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

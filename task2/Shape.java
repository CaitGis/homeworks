package task2;

public interface Shape {
    double getArea();

    default double getPerimeter() {
        return 0.0;
    }

    String getFillColor();

    String getBorderColor();

    default void printInfo(String shapeName) {
        System.out.printf(
                "%s -> [Периметр: %.2f, Площадь: %.2f, Цвет фона: %s, Цвет границ: %s]%n",
                shapeName, getPerimeter(), getArea(), getFillColor(), getBorderColor()
        );
    }
}
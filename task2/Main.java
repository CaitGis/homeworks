package task2;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Серый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Тёмно-зелёный");

        circle.printInfo("Круг");
        rectangle.printInfo("Прямоугольник");
        triangle.printInfo("Треугольник");
    }
}
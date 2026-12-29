package Lesson2_5.task2;

public class ArrayIndexOutOfBoundsDemo {

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        try {
            int value = numbers[5];
            System.out.println("Значение: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
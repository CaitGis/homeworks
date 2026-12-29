package Lesson2_5.task1;

public class ArraySumExample {

    private static final int EXPECTED_SIZE = 4;

    public static int sumMatrix(String[][] matrix) {
        if (matrix == null || matrix.length != EXPECTED_SIZE) {
            throw new MyArraySizeException(
                    "Ожидается массив 4x4, получено строк: "
                            + (matrix == null ? 0 : matrix.length)
            );
        }

        for (int i = 0; i < EXPECTED_SIZE; i++) {
            if (matrix[i] == null || matrix[i].length != EXPECTED_SIZE) {
                throw new MyArraySizeException(
                        "Строка " + i + " имеет неверную длину: "
                                + (matrix[i] == null ? 0 : matrix[i].length)
                );
            }
        }

        int sum = 0;
        for (int row = 0; row < EXPECTED_SIZE; row++) {
            for (int col = 0; col < EXPECTED_SIZE; col++) {
                String cell = matrix[row][col];
                try {
                    sum += Integer.parseInt(cell.trim());
                } catch (NumberFormatException | NullPointerException e) {
                    throw new MyArrayDataException(
                            "Неверные данные в ячейке [" + row + "][" + col + "]: \"" + cell + "\"",
                            row,
                            col
                    );
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        String[][] validMatrix = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] invalidDataMatrix = {
                {"1", "2", "3", "4"},
                {"5", "abc", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        runCheck("Валидный массив", validMatrix);
        runCheck("Массив с ошибкой данных", invalidDataMatrix);
    }

    private static void runCheck(String title, String[][] matrix) {
        System.out.println("=== " + title + " ===");
        try {
            int result = sumMatrix(matrix);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера массива: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных в ячейке [" + e.getRow() + "][" + e.getCol() + "]: " + e.getMessage());
        }
    }
}
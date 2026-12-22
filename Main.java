public class Main {
    public static void main(String[] args) {
        // 2. Массив из 5 товаров
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("De'Longhi Magnifica", "12.10.2025", "De'Longhi", "Italy", 64990.0, true);
        productsArray[1] = new Product("Wacom Intuos Pro", "04.03.2025", "Wacom", "Japan", 34900.0, false);
        productsArray[2] = new Product("Keychron Q1", "19.08.2025", "Keychron", "China", 18500.0, false);
        productsArray[3] = new Product("Sony WH-1000XM5", "27.01.2025", "Sony", "Malaysia", 32990.0, true);
        productsArray[4] = new Product("Artemide Tolomeo", "08.06.2024", "Artemide", "Italy", 21400.0, false);
        System.out.println("=== Товары ===");
        for (Product product : productsArray) {
            product.printInfo();
        }

        // 3. Парк и внутренний класс аттракционов
        System.out.println("\n=== Парк ===");
        Park park = new Park("Центральный парк");
        park.addAttraction("Колесо обозрения", "10:00 - 22:00", 500);
        park.addAttraction("Американские горки", "11:00 - 21:00", 800);
        park.addAttraction("Карусель", "09:00 - 20:00", 300);
        park.printAttractions();
    }
}
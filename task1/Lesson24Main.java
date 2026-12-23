package task1;

public class Lesson24Main {
    public static void main(String[] args) {
        Dog dogBobik = new Dog("Бобик");
        Dog dogRex = new Dog("Рекс");

        Cat[] cats = {
                new Cat("Вася"),
                new Cat("Мурзик"),
                new Cat("Снежок")
        };

        dogBobik.run(150);
        dogBobik.swim(5);
        cats[0].run(180);
        cats[0].swim(1);

        Bowl bowl = new Bowl(25);
        int foodPerCat = 12;

        for (Cat cat : cats) {
            cat.eat(bowl, foodPerCat);
        }

        System.out.println("\n--- Сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.name + ": сыт = " + cat.isSatiety());
        }

        bowl.addFood(30);
        for (Cat cat : cats) {
            if (!cat.isSatiety()) {
                cat.eat(bowl, foodPerCat);
            }
        }

        System.out.println("\n--- Счётчики ---");
        System.out.println("Животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());
    }
}
package task1;

public class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety;

    public Cat(String name) {
        super(name, 200, 0);
        this.satiety = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.decreaseFood(amount)) {
            satiety = true;
            System.out.println(name + " поел " + amount + " ед. еды и теперь сыт.");
        } else {
            System.out.println(name + " не стал есть: в миске недостаточно еды (" + bowl.getFoodAmount() + ").");
        }
    }
}
package task1;

public class Bowl {
    private int foodAmount;

    public Bowl(int foodAmount) {
        this.foodAmount = Math.max(0, foodAmount);
    }

    public int getFoodAmount() {
        return foodAmount;
    }

    public boolean decreaseFood(int amount) {
        if (amount <= 0 || foodAmount < amount) {
            return false;
        }
        foodAmount -= amount;
        return true;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавили " + amount + " ед. еды. Теперь там: " + foodAmount);
        }
    }
}
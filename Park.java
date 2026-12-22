import java.util.ArrayList;
import java.util.List;

public class Park {
    private String name;
    private List<Attraction> attractions = new ArrayList<>();

    public Park(String name) {
        this.name = name;
    }

    public class Attraction {
        private String title;
        private String workingHours;
        private double price;

        public Attraction(String title, String workingHours, double price) {
            this.title = title;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("  - " + title + " (" + workingHours + ") — " + price);
        }
    }

    public void addAttraction(String title, String workingHours, double price) {
        attractions.add(new Attraction(title, workingHours, price));
    }

    public void printAttractions() {
        System.out.println("Парк: " + name);
        for (Attraction attraction : attractions) {
            attraction.printInfo();
        }
    }
}
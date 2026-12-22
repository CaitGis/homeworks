public class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private double price;
    private boolean reservedByBuyer;

    public Product(String name,
                   String productionDate,
                   String manufacturer,
                   String countryOfOrigin,
                   double price,
                   boolean reservedByBuyer) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.reservedByBuyer = reservedByBuyer;
    }

    public void printInfo() {
        System.out.println("Товар: " + name +
                " | Дата производства: " + productionDate +
                " | Производитель: " + manufacturer +
                " | Страна: " + countryOfOrigin +
                " | Цена: " + price +
                " | Забронирован: " + (reservedByBuyer ? "да" : "нет"));
    }
}
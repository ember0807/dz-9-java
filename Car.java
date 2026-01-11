class Car {
    String name;
    int year;
    double price;
    String color;

    public Car(String name, int year, double price, String color) {
        this.name = name;
        this.year = year;
        this.price = price;
        this.color = color;
    }

    @Override
    public String toString() {
        // Формат %.0f уберет копейки для красоты
        return String.format("%-15s | %d | %,12.0f ₽ | %s", name, year, price, color);
    }
}
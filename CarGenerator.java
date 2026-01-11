import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class CarGenerator {
    private static final String[] BRANDS = {"Toyota", "BMW", "Audi", "Mercedes", "Tesla", "Lada", "Ford", "Honda"};
    private static final String[] COLORS = {"Красный", "Синий", "Черный", "Белый", "Серый", "Зеленый"};
    private static final Random random = new Random();

    public static List<Car> generate(int count) {
        List<Car> generatedCars = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            // Случайная марка
            String brand = BRANDS[random.nextInt(BRANDS.length)];
            // Год от 2010 до 2024
            int year = 2010 + random.nextInt(15);
            // Цена от 50000 до 1000000
            double price = 50000 + (950000 * random.nextDouble());
            // Случайный цвет
            String color = COLORS[random.nextInt(COLORS.length)];

            generatedCars.add(new Car(brand, year, price, color));
        }
        return generatedCars;
    }
}

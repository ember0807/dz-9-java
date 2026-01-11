import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько автомобилей сгенерировать? ");
        int count = scanner.nextInt();
        List<Car> cars = CarGenerator.generate(count);

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1. Показать все автомобили");
            System.out.println("2. Фильтр по цвету");
            System.out.println("3. Фильтр по минимальной цене");
            System.out.println("4. Фильтр по диапазону года выпуска");
            System.out.println("0. Выход");
            System.out.print("> ");

            int choice = scanner.nextInt();
            if (choice == 0) break;

            switch (choice) {
                case 1:
                    printCars(cars);
                    break;

                case 2:
                    // Показываем доступные цвета из генератора для удобства
                    System.out.println("Доступные цвета: Красный, Синий, Черный, Белый, Серый, Зеленый");
                    System.out.print("Введите цвет: ");
                    String color = scanner.next();
                    List<Car> byColor = cars.stream()
                            .filter(c -> c.color.equalsIgnoreCase(color))
                            .collect(Collectors.toList());
                    printCars(byColor);
                    break;

                case 3:
                    System.out.print("Введите минимальную цену: ");
                    double minPrice = scanner.nextDouble();
                    List<Car> byPrice = cars.stream()
                            .filter(c -> c.price >= minPrice)
                            .collect(Collectors.toList());
                    printCars(byPrice);
                    break;

                case 4:
                    System.out.print("Введите начальный год: ");
                    int startYear = scanner.nextInt();
                    System.out.print("Введите конечный год: ");
                    int endYear = scanner.nextInt();
                    List<Car> byYear = cars.stream()
                            .filter(c -> c.year >= startYear && c.year <= endYear)
                            .collect(Collectors.toList());
                    printCars(byYear);
                    break;

                default:
                    System.out.println("Неверный ввод!");
            }
        }
        System.out.println("Программа завершена.");
        scanner.close();
    }

    // Вспомогательный метод для красивого вывода списка
    public static void printCars(List<Car> list) {
        if (list.isEmpty()) {
            System.out.println("Машины не найдены.");
        } else {
            System.out.println("\nНазвание        | Год  | Цена      | Цвет");
            System.out.println("------------------------------------------------");
            list.forEach(System.out::println);
            System.out.println("Всего найдено: " + list.size());
        }
    }
}

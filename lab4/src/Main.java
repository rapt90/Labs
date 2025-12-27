import java.util.ArrayList;
import java.util.List;

// Класс Tribe (Племя)
class Tribe {
    private final String name;         // название племени
    private final int population;      // численность
    private final boolean knowsFire;   // знакомство с огнем

    // Конструктор
    public Tribe(String name, int population, boolean knowsFire) {
        this.name = name;
        this.population = population;
        this.knowsFire = knowsFire;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public boolean knowsFire() {
        return knowsFire;
    }

    @Override
    public String toString() {
        return "Племя: " + name +
                ", Численность: " + population +
                ", Знает огонь: " + (knowsFire ? "Да" : "Нет");
    }
}

// Основной класс для демонстрации
public class Main {
    public static void main(String[] args) {
        // Создаем список племен
        List<Tribe> tribes = new ArrayList<>();

        // Добавляем племена
        tribes.add(new Tribe("Амазонки", 150, true));
        tribes.add(new Tribe("Варвары", 300, false));
        tribes.add(new Tribe("Эльфы", 200, true));
        tribes.add(new Tribe("Гномы", 180, true));
        tribes.add(new Tribe("Орки", 400, false));
        tribes.add(new Tribe("Люди", 500, true));

        // Выводим информацию о всех племенах
        System.out.println("Список племен:");
        System.out.println("=".repeat(50));
        for (Tribe tribe : tribes) {
            System.out.println(tribe);
        }
        System.out.println("=".repeat(50));

        // Подсчет общей численности
        int totalPopulation = 0;
        for (Tribe tribe : tribes) {
            totalPopulation += tribe.getPopulation();
        }

        // Подсчет племен, знакомых с огнем
        int tribesWithFire = 0;
        int populationWithFire = 0;
        for (Tribe tribe : tribes) {
            if (tribe.knowsFire()) {
                tribesWithFire++;
                populationWithFire += tribe.getPopulation();
            }
        }

        // Выводим результаты
        System.out.println("\nРезультаты подсчета:");
        System.out.println("=".repeat(50));
        System.out.println("Общая численность всех племен: " + totalPopulation);
        System.out.println("Количество племен, знакомых с огнем: " + tribesWithFire);
        System.out.println("Общая численность племен, знакомых с огнем: " + populationWithFire);
        System.out.println("Доля племен, знающих огонь: " +
                String.format("%.1f%%", (tribesWithFire * 100.0 / tribes.size())));
        System.out.println("Доля населения, знающего огонь: " +
                String.format("%.1f%%", (populationWithFire * 100.0 / totalPopulation)));
    }
}
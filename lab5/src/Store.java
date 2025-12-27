import java.util.Scanner;

public class Store {
    private final String productName;   // название товара
    private final int quantity;         // количество на складе
    private final double pricePerUnit;  // цена за единицу товара

    // Конструктор
    public Store(String productName, int quantity, double pricePerUnit) {
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
    }

    // Метод toString для вывода информации
    @Override
    public String toString() {
        double totalValue = quantity * pricePerUnit;
        return "Товар: " + productName +
                ", Количество: " + quantity +
                ", Цена за единицу: " + String.format("%.2f", pricePerUnit) +
                ", Общая стоимость: " + String.format("%.2f", totalValue);
    }

    // Пример использования с ручным вводом
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название товара: ");
        String name = scanner.nextLine();

        System.out.print("Введите количество: ");
        int qty = scanner.nextInt();

        System.out.print("Введите цену за единицу: ");
        double price = scanner.nextDouble();

        Store storeItem = new Store(name, qty, price);
        System.out.println("\nИнформация о товаре:");
        System.out.println(storeItem);

        scanner.close();
    }
}

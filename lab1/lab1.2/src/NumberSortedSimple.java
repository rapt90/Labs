import java.util.Scanner;

class NumberSortedSimple {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter three integers:");
        int[] numbers = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Прямое сравнение для 3-х чисел
        int[] ascending = numbers.clone();
        int a = ascending[0], b = ascending[1], c = ascending[2];

        // Сортировка прямыми сравнениями
        if (a > b) {
            int temp = a;
            a = b;
            b = temp; }

        if (a > c) {
            int temp = a;
            a = c;
            c = temp; }

        if (b > c) {
            int temp = b;
            b = c;
            c = temp; }

        ascending[0] = a;
        ascending[1] = b;
        ascending[2] = c;

        int[] descending = {c, b, a};

        System.out.println("\nSorted numbers:");

        System.out.print("Ascending order: [");
        for (int i = 0; i < ascending.length; i++) {
            System.out.print(ascending[i]);
            if (i < ascending.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("Descending order: [");
        for (int i = 0; i < descending.length; i++) {
            System.out.print(descending[i]);
            if (i < descending.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        scanner.close();
    }
}
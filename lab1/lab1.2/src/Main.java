import java.util.Arrays;
import java.util.Scanner;
 class NumberSorterSimple {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter three integers:");
        int[] numbers = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Сортировка в порядке возрастания
        int[] ascending = numbers.clone();
        Arrays.sort(ascending);

        int[] descending = new int[3];
        for (int i = 0; i < 3; i++) {
            descending[i] = ascending[2 - i];
        }

        System.out.println("\nSorted numbers:");
        System.out.println("Ascending order: " + Arrays.toString(ascending));
        System.out.println("Descending order: " + Arrays.toString(descending));

        scanner.close();
    }
}
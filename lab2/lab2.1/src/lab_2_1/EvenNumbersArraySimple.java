package lab_2_1;

public class EvenNumbersArraySimple {
    public static void main(String[] args) {
        int[] evenNumbers = new int[10];

        for (int i = 0; i < evenNumbers.length; i++) {
            evenNumbers[i] = (i + 1) * 2; // Формула для чётных чисел: 2, 4, 6, 8
        }

        System.out.println("Even numbers in a row:");
        for (int i = 0; i < evenNumbers.length; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        System.out.println("Even numbers in a column:");
        for (int i = 0; i < evenNumbers.length; i++) {
            System.out.println(evenNumbers[i]);
        }
    }
}
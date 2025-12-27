import java.util.Scanner;

public class MatrixAverageSubtractionManual {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rows number: ");
        int rows = scanner.nextInt();
        System.out.print("Enter columns number: ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            System.out.println("Row " + (i + 1) + ":");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nOriginal matrix:");
        printMatrix(matrix);

        double[][] resultMatrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            // Вычисление среднего арифметического для строки
            double sum = 0;
            for (int j = 0; j < cols; j++) {
                sum += matrix[i][j];
            }
            double average = sum / cols;

            // Вычитание среднего из каждого элемента строки
            for (int j = 0; j < cols; j++) {
                resultMatrix[i][j] = matrix[i][j] - average;
            }
        }

        System.out.println("\nMatrix after subtracting the arithmetic mean:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%.2f\t", resultMatrix[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

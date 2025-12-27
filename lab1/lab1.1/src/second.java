import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter something: ");
        String str = sc.nextLine();
        StringBuilder result = new StringBuilder();
        for (int i = str.length()-1; i>=0; i--) { //Цикл for для перебора строки в обратном порядке
            result.append(str.charAt(i)); //  Добавление текущего символа в конец объекта StringBuilder
        }
        System.out.println(result);
    }
}

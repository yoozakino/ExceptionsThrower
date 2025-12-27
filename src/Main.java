import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = 0;
        int b = 0;

        while(true) {
            try {
                System.out.print("Введите первое число: ");
                a = scanner.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Ошибка! Нужно ввести целое число");
                scanner.next();
            }
        }

        while(true) {
            try {
                System.out.print("Введите второе число: ");
                b = scanner.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Ошибка! Нужно ввести целое число");
                scanner.next();
            }
        }

        int sum = a + b;
        System.out.println("Сумма: " + a + " + " + b + " = " + sum);

        scanner.close();
    }
}
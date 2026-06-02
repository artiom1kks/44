import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Задание 1 - Вариант 1
 * Разработать алгоритм с проверкой условий
 * Вычислить функцию:
 * f(x) = { x        при x ∈ [1,3)
 *        { dx² + x + b  при x = 3
 */
public class Task1Variant1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(50));
        System.out.println("Задание 1 - Вариант 1: Условные операторы (if-else)");
        System.out.println("=".repeat(50));

        try {
            System.out.print("\nВведите значение x: ");
            double x = sc.nextDouble();

            System.out.print("Введите значение d: ");
            double d = sc.nextDouble();

            System.out.print("Введите значение b: ");
            double b = sc.nextDouble();

            double result;

            // Проверка условий
            if (x >= 1 && x < 3) {
                result = x;
                System.out.printf("\n✓ x ∈ [1, 3)%n");
                System.out.printf("f(%.2f) = %.2f%n", x, result);
            } else if (x == 3) {
                result = d * x * x + x + b;
                System.out.printf("\n✓ x = 3%n");
                System.out.printf("f(%.2f) = %.2f*%.2f² + %.2f + %.2f = %.2f%n",
                        x, d, x, x, b, result);
            } else {
                System.out.printf("\n✗ x = %.2f не входит в область определения [1, 3]%n", x);
                sc.close();
                return;
            }

            System.out.println("\n" + "=".repeat(50));
            System.out.printf("Результат: f(%.2f) = %.2f%n", x, result);
            System.out.println("=".repeat(50));

        } catch (InputMismatchException e) {
            System.out.println("❌ Ошибка ввода! Введите корректные числа.");
        }

        sc.close();
    }
}
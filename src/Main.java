import java.util.Scanner;

class MultiplicationWithoutOperator {

    // Метод 1. Через сложение
    public static int multiplyByAddition(int a, int b) {
        int result = 0;
        int absB = Math.abs(b);
        for (int i = 0; i < absB; i++) {
            result += a;
        }
        return (b < 0) ? -result : result;
    }

    // Метод 2. Через рекурсивное сложение
    public static int multiplyByAdditionRecursive(int a, int b) {
        if (b == 0) return 0;
        if (b > 0) return a + multiplyByAdditionRecursive(a, b - 1);
        return -multiplyByAdditionRecursive(a, -b);
    }

    // Метод 3. Через битовые сдвиги
    public static int multiplyByBits(int a, int b) {
        int result = 0;
        int absB = Math.abs(b);
        int multiplier = a;
        while (absB > 0) {
            if ((absB & 1) == 1) {
                result += multiplier;
            }
            multiplier <<= 1;
            absB >>= 1;
        }
        return (b < 0) ? -result : result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое целое число: ");
        int a = scanner.nextInt();

        System.out.print("Введите второе целое число: ");
        int b = scanner.nextInt();

        System.out.println("Результат (сложение): " + multiplyByAddition(a, b));
        System.out.println("Результат (рекурсия): " + multiplyByAdditionRecursive(a, b));
        System.out.println("Результат (битовые сдвиги): " + multiplyByBits(a, b));

        scanner.close();
    }
}
// массив
 // деление
// квадратом


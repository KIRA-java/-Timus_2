import java.util.Scanner;

public class task_1139 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        if (in.hasNextInt()) {
            int n = in.nextInt();
            int m = in.nextInt();

            // Переходим от количества улиц/авеню к количеству кварталов
            int a = n - 1;
            int b = m - 1;

            // Вычисляем результат по формуле: A + B - НОД(A, B)
            int result = a + b - gcd(a, b);

            System.out.println(result);
        }
        in.close();
    }

    // Метод для поиска наибольшего общего делителя (Алгоритм Евклида)
    private static int gcd(int x, int y) {
        while (y != 0) {
            int temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}
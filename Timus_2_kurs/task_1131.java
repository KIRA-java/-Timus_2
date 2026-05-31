import java.util.Scanner;

public class task_1131 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long k = sc.nextLong();

        long current = 1; // начальный компьютер
        long hours = 0;

        // Этап 1: Экспоненциальное копирование (удвоение)
        while (current <= k && current < n) {
            current *= 2;
            hours++;
        }

        // Этап 2: Линейное копирование (если остались компьютеры)
        if (current < n) {
            long remaining = n - current;
            hours += (remaining + k - 1) / k; // округление вверх
        }

        System.out.println(hours);
    }
}
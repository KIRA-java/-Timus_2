package Timus_2_kurs;

import java.math.BigInteger;
import java.util.Scanner;

public class task_1108 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();

        // Начинаем с двойки
        BigInteger current = BigInteger.valueOf(2);

        for (int i = 0; i < n; i++) {
            System.out.println(current);

            // Вычисляем следующий элемент: current * (current - 1) + 1
            BigInteger next = current.multiply(current.subtract(BigInteger.ONE)).add(BigInteger.ONE);
            current = next;
        }
    }
}
import java.util.*;

public class task_1118 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int j = sc.nextInt();

        // Массив для хранения суммы делителей (sigma)
        long[] sigma = new long[j + 1];
        for (int k = 1; k <= j; k++) {
            for (int m = k; m <= j; m += k) {
                sigma[m] += k;
            }
        }

        double minTriviality = Double.MAX_VALUE;
        int result = j;

        // Ищем число с минимальной тривиальностью
        for (int k = j; k >= i; k--) {
            // Тривиальность = (sigma(k) - k) / k
            double currentTriviality = (double) (sigma[k] - k) / k;

            if (currentTriviality < minTriviality) {
                minTriviality = currentTriviality;
                result = k;
            }
            // Если нашли простое число (T = 1/k), оно будет минимальным
            if (minTriviality == 0) break;
        }
        System.out.println(result);
    }
}
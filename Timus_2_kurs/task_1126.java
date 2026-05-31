import java.io.*;
import java.util.*;

public class task_1126 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Читаем M
        int m = Integer.parseInt(br.readLine());

        List<Integer> list = new ArrayList<>();
        while (true) {
            int val = Integer.parseInt(br.readLine());
            if (val == -1) break;
            list.add(val);
        }

        // Deque хранит индексы элементов
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < list.size(); i++) {
            // Удаляем индексы элементов, которые вышли из окна
            if (!deque.isEmpty() && deque.peekFirst() <= i - m) {
                deque.removeFirst();
            }

            // Удаляем все элементы, которые меньше текущего (они больше не нужны)
            while (!deque.isEmpty() && list.get(deque.peekLast()) <= list.get(i)) {
                deque.removeLast();
            }

            deque.addLast(i);

            // Начиная с M-1 элемента, выводим максимум (он всегда первый в очереди)
            if (i >= m - 1) {
                System.out.println(list.get(deque.peekFirst()));
            }
        }
    }
}
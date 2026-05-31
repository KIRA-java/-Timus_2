package Timus_2_kurs;

import java.io.InputStream;
import java.io.PrintWriter;

public class task_1100 {
    public static void main(String[] args) throws Exception {
        InputStream in = System.in;
        int n = readInt(in);

        // Корзины для результатов от 0 до 100
        int[] head = new int[101];
        int[] tail = new int[101];
        for (int i = 0; i <= 100; i++) {
            head[i] = -1;
            tail[i] = -1;
        }

        // Массивы для хранения данных вместо объектов, чтобы сэкономить память
        int[] next = new int[n];
        int[] ids = new int[n];

        for (int i = 0; i < n; i++) {
            int id = readInt(in);
            int m = readInt(in);

            ids[i] = id;
            next[i] = -1;

            // Добавляем команду в конец соответствующей корзины (сохраняет стабильность)
            if (head[m] == -1) {
                head[m] = i;
            } else {
                next[tail[m]] = i;
            }
            tail[m] = i;
        }

        // Быстрый вывод
        PrintWriter out = new PrintWriter(System.out);
        for (int m = 100; m >= 0; m--) {
            int curr = head[m];
            while (curr != -1) {
                out.print(ids[curr]);
                out.print(' ');
                out.println(m);
                curr = next[curr];
            }
        }
        out.flush();
    }

    // Кастомный метод для максимально быстрого чтения чисел
    private static int readInt(InputStream in) throws Exception {
        int c = in.read();
        while (c <= 32) {
            if (c == -1) return -1;
            c = in.read();
        }
        int res = 0;
        while (c > 32) {
            res = res * 10 + (c - '0');
            c = in.read();
        }
        return res;
    }
}
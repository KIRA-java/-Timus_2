package Timus_2_kurs;

import java.io.InputStream;
import java.util.Arrays;

public class task_1109 {

    // Массивы для быстрого хранения графа без использования объектов (экономим память и время)
    static int[] head;
    static int[] to;
    static int[] nextEdge;

    // Массивы для алгоритма Куна
    static int[] match;
    static int[] used;
    static int version = 0; // Используем версию для очистки used за O(1)

    public static void main(String[] args) throws Exception {
        InputStream in = System.in;

        int m = readInt(in);
        if (m == -1) return; // Конец файла
        int n = readInt(in);
        int k = readInt(in);

        // Инициализируем массивы графа
        head = new int[m + 1];
        Arrays.fill(head, -1);
        to = new int[k];
        nextEdge = new int[k];

        // Считываем рёбра (ориентируем от доли A к доле B)
        for (int i = 0; i < k; i++) {
            int u = readInt(in);
            int v = readInt(in);

            to[i] = v;
            nextEdge[i] = head[u];
            head[u] = i;
        }

        match = new int[n + 1];
        used = new int[m + 1];
        int matchesCount = 0;

        // Жадная эвристика: пытаемся найти начальное паросочетание быстрым проходом.
        // Значительно ускоряет последующий алгоритм Куна.
        boolean[] preMatched = new boolean[m + 1];
        for (int i = 1; i <= m; i++) {
            for (int e = head[i]; e != -1; e = nextEdge[e]) {
                int v = to[e];
                if (match[v] == 0) {
                    match[v] = i;
                    preMatched[i] = true;
                    matchesCount++;
                    break;
                }
            }
        }

        // Классический алгоритм Куна
        for (int i = 1; i <= m; i++) {
            if (!preMatched[i]) {
                version++; // Увеличиваем версию вместо Arrays.fill(used, 0)
                if (dfs(i)) {
                    matchesCount++;
                }
            }
        }

        // По теореме Галлаи
        System.out.println(m + n - matchesCount);
    }

    // Поиск увеличивающей цепи (DFS для алгоритма Куна)
    static boolean dfs(int v) {
        if (used[v] == version) return false;
        used[v] = version;

        for (int e = head[v]; e != -1; e = nextEdge[e]) {
            int u = to[e];
            if (match[u] == 0 || dfs(match[u])) {
                match[u] = v;
                return true;
            }
        }
        return false;
    }

    // Сверхбыстрый сканер целых чисел
    static int readInt(InputStream in) throws Exception {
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
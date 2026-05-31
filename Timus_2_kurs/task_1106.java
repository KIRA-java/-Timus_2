package Timus_2_kurs;

import java.util.Scanner;

public class task_1106 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();

        // Матрица смежности для графа (так как N <= 100, памяти хватит с огромным запасом)
        boolean[][] adj = new boolean[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            while (true) {
                int friend = scanner.nextInt();
                if (friend == 0) break;
                adj[i][friend] = true;
            }
        }

        // Массив для хранения номера команды (0 - не в команде, 1 - первая, 2 - вторая)
        int[] team = new int[n + 1];
        int team1Count = 0;

        // Очередь для обхода в ширину (BFS)
        int[] q = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            // Если человек еще не распределен, начинаем с него новую компоненту связности
            if (team[i] == 0) {
                int head = 0, tail = 0;

                // Отправляем его в первую команду
                q[tail++] = i;
                team[i] = 1;
                team1Count++;

                // Запускаем обход его друзей и друзей его друзей
                while (head < tail) {
                    int v = q[head++];
                    for (int u = 1; u <= n; u++) {
                        // Если u - друг v, и он еще не в команде
                        if (adj[v][u] && team[u] == 0) {
                            // Отправляем друга в команду, противоположную команде v
                            team[u] = (team[v] == 1) ? 2 : 1;

                            if (team[u] == 1) {
                                team1Count++;
                            }
                            q[tail++] = u;
                        }
                    }
                }
            }
        }

        // Вывод результатов
        System.out.println(team1Count);
        boolean first = true;
        for (int i = 1; i <= n; i++) {
            if (team[i] == 1) {
                if (!first) System.out.print(" ");
                System.out.print(i);
                first = false;
            }
        }
        System.out.println();
    }
}
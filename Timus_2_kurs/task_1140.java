import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class task_1140 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        if (!in.hasNextInt()) return;
        int n = in.nextInt();

        int xIn = 0, yIn = 0, zIn = 0;

        // Считываем исходный маршрут
        for (int i = 0; i < n; i++) {
            String dir = in.next();
            int len = in.nextInt();
            if (dir.equals("X")) xIn += len;
            else if (dir.equals("Y")) yIn += len;
            else if (dir.equals("Z")) zIn += len;
        }

        // Нам нужен обратный путь, поэтому меняем знаки
        int x = -xIn;
        int y = -yIn;
        int z = -zIn;

        // Шаг 1: Избавляемся от X, переведя его в Y и Z
        y += x;
        z -= x;
        x = 0;

        // Шаг 2: Если Y и Z имеют противоположные знаки, их можно сократить через X
        if (y > 0 && z < 0) {
            int k = Math.min(y, -z);
            x += k;
            y -= k;
            z += k;
        } else if (y < 0 && z > 0) {
            int k = Math.min(-y, z);
            x -= k;
            y += k;
            z -= k;
        }

        // Собираем ненулевые результаты
        List<String> results = new ArrayList<>();
        if (x != 0) results.add("X " + x);
        if (y != 0) results.add("Y " + y);
        if (z != 0) results.add("Z " + z);

        // Выводим количество отрезков и сами отрезки
        System.out.println(results.size());
        for (String res : results) {
            System.out.println(res);
        }

        in.close();
    }
}
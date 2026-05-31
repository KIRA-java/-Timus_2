import java.util.*;

public class task_1112 {
    static class Segment implements Comparable<Segment> {
        int a, b;
        Segment(int a, int b) {
            this.a = a;
            this.b = b;
        }
        // Сортируем по правой границе
        public int compareTo(Segment other) {
            return Integer.compare(this.b, other.b);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        Segment[] segments = new Segment[n];
        for (int i = 0; i < n; i++) {
            segments[i] = new Segment(sc.nextInt(), sc.nextInt());
        }

        Arrays.sort(segments);

        List<Segment> result = new ArrayList<>();
        int lastEnd = -1000; // Меньше любой возможной координаты (-999)

        for (Segment s : segments) {
            if (s.a >= lastEnd) {
                result.add(s);
                lastEnd = s.b;
            }
        }

        System.out.println(result.size());
        // Сортируем результат по левой границе, как требуется в условии
        result.sort(Comparator.comparingInt(s -> s.a));
        for (Segment s : result) {
            System.out.println(s.a + " " + s.b);
        }
    }
}
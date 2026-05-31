import java.util.Scanner;

public class task_1123 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char[] chars = s.toCharArray();
        int n = chars.length;

        // 1. Создаем потенциальный палиндром, зеркально отражая левую часть
        for (int i = 0; i < n / 2; i++) {
            chars[n - 1 - i] = chars[i];
        }

        // 2. Проверяем, не стал ли он меньше исходного
        if (new String(chars).compareTo(s) < 0) {
            // Если меньше, увеличиваем "середину" на 1
            int mid = (n - 1) / 2;
            while (mid >= 0) {
                if (chars[mid] == '9') {
                    chars[mid] = '0';
                    chars[n - 1 - mid] = '0';
                    mid--;
                } else {
                    chars[mid]++;
                    chars[n - 1 - mid] = chars[mid];
                    break;
                }
            }
        }
        System.out.println(new String(chars));
    }
}
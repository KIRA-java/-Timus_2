package Timus_2_kurs;

import java.io.InputStream;
import java.io.PrintWriter;

public class task_1102 {

    // Глобальные переменные для нашего собственного сверхбыстрого сканера
    static InputStream in;
    static byte[] buf = new byte[1024 * 64];
    static int head = 0, tail = 0;

    // Метод для побайтового чтения
    static int read() throws Exception {
        if (head >= tail) {
            head = 0;
            tail = in.read(buf, 0, buf.length);
            if (tail <= 0) return -1;
        }
        return buf[head++];
    }

    public static void main(String[] args) throws Exception {
        in = System.in;

        // Читаем количество строк N
        int c = read();
        while (c <= 32) {
            if (c == -1) return;
            c = read();
        }
        int n = 0;
        while (c > 32) {
            n = n * 10 + (c - '0');
            c = read();
        }

        // Общий буфер для хранения текущей строки.
        // 4 000 005 байт = всего ~4 МБ памяти (укладываемся в 16 МБ)
        byte[] s = new byte[4000005];
        PrintWriter out = new PrintWriter(System.out);

        for (int k = 0; k < n; k++) {
            // Пропускаем пробельные символы и переводы строк
            while (c <= 32 && c != -1) c = read();
            if (c == -1) break;

            // Считываем текущую строку в буфер
            int len = 0;
            while (c > 32) {
                s[len++] = (byte) c;
                c = read();
            }

            // Жадная проверка с КОНЦА в НАЧАЛО
            int i = len;
            boolean ok = true;
            while (i > 0) {
                // Проверяем "one"
                if (i >= 3 && s[i-1] == 'e' && s[i-2] == 'n' && s[i-3] == 'o') {
                    i -= 3;
                }
                // Проверяем "in"
                else if (i >= 2 && s[i-1] == 'n' && s[i-2] == 'i') {
                    i -= 2;
                }
                // Проверяем "puton"
                else if (i >= 5 && s[i-1] == 'n' && s[i-2] == 'o' && s[i-3] == 't' && s[i-4] == 'u' && s[i-5] == 'p') {
                    i -= 5;
                }
                // Проверяем "out"
                else if (i >= 3 && s[i-1] == 't' && s[i-2] == 'u' && s[i-3] == 'o') {
                    i -= 3;
                }
                // Проверяем "input"
                else if (i >= 5 && s[i-1] == 't' && s[i-2] == 'u' && s[i-3] == 'p' && s[i-4] == 'n' && s[i-5] == 'i') {
                    i -= 5;
                }
                // Проверяем "output"
                else if (i >= 6 && s[i-1] == 't' && s[i-2] == 'u' && s[i-3] == 'p' && s[i-4] == 't' && s[i-5] == 'u' && s[i-6] == 'o') {
                    i -= 6;
                }
                // Если ничего не подошло, значит составить строку нельзя
                else {
                    ok = false;
                    break;
                }
            }

            // Если ошибок не было и мы успешно дошли до начала строки (i == 0)
            if (ok && i == 0) {
                out.println("YES");
            } else {
                out.println("NO");
            }
        }

        out.flush();
    }
}
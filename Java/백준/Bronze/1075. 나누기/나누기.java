import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int N = Integer.parseInt(br.readLine());
        int F = Integer.parseInt(br.readLine());

        int base = (N / 100) * 100;
        int result = 0;

        for (int i = 0; i <= 99; i++) {
            if ((base + i) % F == 0) {
                result = i;
                break;
            }
        }

        sb.append(String.format("%02d", result));
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
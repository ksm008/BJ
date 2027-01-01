import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int N = Integer.parseInt(br.readLine());
        int K = Integer.parseInt(br.readLine());

        if (K > N || K == 0) {
            sb.append(0);
        } else {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] sensors = new int[N];
            for (int i = 0; i < N; i++) {
                sensors[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(sensors);

            int[] dist = new int[N - 1];
            for (int i = 0; i < N - 1; i++) {
                dist[i] = Math.abs(sensors[i] - sensors[i + 1]);
            }
            Arrays.sort(dist);

            int result = 0;
            for (int i = 0; i < N - K; i++) {
                result += dist[i];
            }
            sb.append(result);
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
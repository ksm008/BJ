import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();
    static int N, M;
    static int[] arr, btrkArray;

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr = new int[N];
        btrkArray = new int[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        btrk(0);

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }

    static void btrk(int depth) {
        if (depth == M) {
            for (int value : btrkArray) {
                sb.append(value).append(" ");
            }
            sb.append("\n");
            return;
        }
        for (int value : arr) {
            if (depth > 0) {
                if (btrkArray[depth - 1] == value || btrkArray[depth - 1] > value) {
                    continue;
                }
            }
            btrkArray[depth] = value;
            btrk(depth + 1);
        }
    }
}
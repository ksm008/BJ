import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] cnt = new int[4];
        char[] dna = {'A', 'C', 'G', 'T'};

        String[] strings = new String[N];
        String result = "";
        int distance = 0;

        for (int i = 0; i < N; i++) {
            strings[i] = br.readLine();
        }

        for (int i = 0; i < M; i++) {
            char max = 0;
            int temp = 0;

            for (int j = 0; j < N; j++) {
                char ch = strings[j].charAt(i);
                cnt["ACGT".indexOf(ch)]++;
            }

            for (int j = 0; j < 4; j++) {
                if (temp < cnt[j]) {
                    max = dna[j];
                    temp = cnt[j];
                }
            }

            Arrays.fill(cnt, 0);
            result += max;
            distance += (N - temp);
        }

        sb.append(result).append('\n').append(distance);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int T = Integer.parseInt(br.readLine());

        for (int t = 0; t < T; t++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());

            if (N > 32) {
                sb.append(0).append('\n');
                continue;
            }

            String[] mbti = new String[N];
            for (int i = 0; i < N; i++) {
                mbti[i] = st.nextToken();
            }

            int min = 12;

            outer:
            for (int i = 0; i < N; i++) {
                for (int j = i + 1; j < N; j++) {
                    for (int k = j + 1; k < N; k++) {
                        int dist = getDist(mbti[i], mbti[j]) + getDist(mbti[j], mbti[k]) + getDist(mbti[i], mbti[k]);

                        if (dist < min) {
                            min = dist;
                        }

                        if (min == 0) {
                            break outer;
                        }
                    }
                }
            }
            sb.append(min).append('\n');
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }

    static int getDist(String a, String b) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}
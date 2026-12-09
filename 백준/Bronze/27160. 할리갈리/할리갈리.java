import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int N = Integer.parseInt(br.readLine());
        // 아니 해시맵 존재 자체를 잊어버렸네 ㅅㅂ
        // 0 - 딸기, 1 - 바나나, 2 - 라임, 3 - 플럼
        int[] cards = new int[4];

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String fruit = st.nextToken();
            int count = Integer.parseInt(st.nextToken());
            if (fruit.equals("STRAWBERRY")) cards[0] += count;
            else if (fruit.equals("BANANA")) cards[1] += count;
            else if (fruit.equals("LIME")) cards[2] += count;
            else cards[3] += count;
        }

        String result = "NO";
        for (int i = 0; i < 4; i++) {
            if (cards[i] == 5) {
                result = "YES";
                break;
            }
        }

        sb.append(result);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
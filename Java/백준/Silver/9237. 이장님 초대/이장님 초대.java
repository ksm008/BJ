import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            list.add(Integer.parseInt(st.nextToken()));
        }

        Collections.sort(list, Collections.reverseOrder());

        int result = 0;

        for (int i = 0; i < N; i++) {
            int grownDays = (i + 1) + list.get(i);
            if (grownDays > result) result = grownDays;
        }

        sb.append(result + 1);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
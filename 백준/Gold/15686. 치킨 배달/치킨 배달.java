import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    static int M;
    static int result = Integer.MAX_VALUE;
    static boolean[] selected;
    static ArrayList<int[]> house;
    static ArrayList<int[]> chicken;

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());


        house = new ArrayList<>();
        chicken = new ArrayList<>();

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= N; j++) {
                int value = Integer.parseInt(st.nextToken());
                if (value == 1) {
                    house.add(new int[]{i, j});
                } else if (value == 2) {
                    chicken.add(new int[]{i, j});
                }
            }
        }

        selected = new boolean[chicken.size()];
        backtrack(0, 0);

        sb.append(result);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }

    static void backtrack(int start, int depth) {
        if (depth == M) {
            int tempDist = 0;

            for (int i = 0; i < house.size(); i++) {
                int[] h = house.get(i);
                int houseChicdist = Integer.MAX_VALUE;

                for (int j = 0; j < chicken.size(); j++) {
                    if (selected[j]) {
                        int[] chic = chicken.get(j);
                        int dist = Math.abs(h[0] - chic[0]) + Math.abs(h[1] - chic[1]);
                        houseChicdist = Math.min(houseChicdist, dist);
                    }
                }
                tempDist += houseChicdist;
            }
            result = Math.min(result, tempDist);

            return;
        }

        for (int i = start; i < chicken.size(); i++) {
            selected[i] = true;
            backtrack(i + 1, depth + 1);
            selected[i] = false;
        }
    }
}
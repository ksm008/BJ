import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();
    static int[][] matrix;
    static int onePosCnt = 0;
    static int zeroCnt = 0;
    static int oneNegCnt = 0;

    public static void main(String[] args) throws IOException {
        int N = Integer.parseInt(br.readLine());
        matrix = new int[N][N];

        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                matrix[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        recursion(0, 0, N);
        sb.append(oneNegCnt).append("\n").append(zeroCnt).append("\n").append(onePosCnt);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }

    static boolean check(int row, int col, int size) {
        int start = matrix[row][col];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (matrix[row + i][col + j] != start) {
                    return false;
                }
            }
        }
        return true;
    }

    static void recursion(int row, int col, int size) {
        boolean result = check(row, col, size);
        if (result) {
            if (matrix[row][col] == 0) {
                zeroCnt++;
            } else if (matrix[row][col] == -1) {
                oneNegCnt++;
            } else {
                onePosCnt++;
            }
        } else {
            int newSize = size / 3;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    recursion(row + i * newSize, col + j * newSize, newSize);
                }
            }
        }
    }
}
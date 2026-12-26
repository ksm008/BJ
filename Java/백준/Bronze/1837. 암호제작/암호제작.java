import java.io.*;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        BigInteger P = new BigInteger(st.nextToken());

        int K = Integer.parseInt(st.nextToken());
        for (int i = 2; i < K; i++) {
            if (P.remainder(BigInteger.valueOf(i)).equals(BigInteger.ZERO)) {
                sb.append("BAD ").append(i);
                break;
            }
        }

        if (sb.length() == 0) {
            sb.append("GOOD");
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
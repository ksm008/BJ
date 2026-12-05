import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine(), "-");
        st.nextToken();
        int month = Integer.parseInt(st.nextToken());
        int day = Integer.parseInt(st.nextToken());

        if (month < 9 || (month == 9 && day <= 16)) {
            sb.append("GOOD");
        } else {
            sb.append("TOO LATE");
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
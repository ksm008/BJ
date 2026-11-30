import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        String str = br.readLine();
        int len = str.length();
        int cnt = 0;

        for (int i = 0; i < len - 3; i++) {
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(i + 1);
            char ch3 = str.charAt(i + 2);
            char ch4 = str.charAt(i + 3);

            if (ch1 == 'D' && ch2 == 'K' && ch3 == 'S' && ch4 == 'H') {
                cnt++;
            }
        }

        sb.append(cnt);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
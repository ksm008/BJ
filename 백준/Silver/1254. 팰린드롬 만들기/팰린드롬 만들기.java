import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        String str = br.readLine();
        int len = str.length();

        for (int i = 0; i < len; i++) {
            boolean flag = true;
            int startIdx = i;
            int lastIdx = len - 1;

            while (startIdx < lastIdx) {
                if (str.charAt(startIdx) != str.charAt(lastIdx)) {
                    flag = false;
                    break;
                }
                startIdx++;
                lastIdx--;
            }

            if (flag) {
                sb.append(len + i);
                break;
            }
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}
import java.io.*;  
import java.util.Arrays;  
import java.util.StringTokenizer;  
  
public class Main {  
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));  
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));  
    static StringBuilder sb = new StringBuilder();  
  
    public static void main(String[] args) throws IOException {  
        int N = Integer.parseInt(br.readLine());  
        StringTokenizer st = new StringTokenizer(br.readLine());  
  
        int[][] array = new int[N][2];  
        int[] result = new int[N];  
  
        for (int i = 0; i < N; i++) {  
            array[i][0] = Integer.parseInt(st.nextToken());  
            array[i][1] = i;  
        }  
  
        Arrays.sort(array, (a, b) -> {  
            if (a[0] == b[0]) {  
                return a[1] - b[1];  
            }  
            return a[0] - b[0];  
        });  
  
        for (int i = 0; i < N; i++) {  
            int idx = array[i][1];  
            result[idx] = i;  
        }  
  
        for (int i = 0; i < N; i++) {  
            sb.append(result[i]).append(" ");  
        }  
  
        bw.write(sb.toString());  
        bw.flush();  
        bw.close();  
        br.close();  
    }  
}
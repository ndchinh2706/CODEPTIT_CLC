import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("MONHOC.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] mh = new String[n][3];
        for (int i = 0; i < n; i++) {
            mh[i][0] = br.readLine().trim();
            mh[i][1] = br.readLine().trim();
            mh[i][2] = br.readLine().trim();
        }
        br.close();
        Arrays.sort(mh, (a, b) -> a[1].compareTo(b[1]));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(mh[i][0]).append(' ').append(mh[i][1]).append(' ').append(mh[i][2]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

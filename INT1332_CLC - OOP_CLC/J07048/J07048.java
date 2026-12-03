import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("SANPHAM.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] sp = new String[n][4];
        for (int i = 0; i < n; i++) {
            sp[i][0] = br.readLine().trim();
            sp[i][1] = br.readLine().trim();
            sp[i][2] = br.readLine().trim();
            sp[i][3] = br.readLine().trim();
        }
        br.close();
        Arrays.sort(sp, (a, b) -> {
            double ga = Double.parseDouble(a[2]), gb = Double.parseDouble(b[2]);
            if (ga != gb) return Double.compare(gb, ga);
            return a[0].compareTo(b[0]);
        });
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(sp[i][0]).append(' ').append(sp[i][1]).append(' ')
              .append(sp[i][2]).append(' ').append(sp[i][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

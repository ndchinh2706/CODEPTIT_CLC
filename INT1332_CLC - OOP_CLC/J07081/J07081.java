import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("SINHVIEN.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] sv = new String[n][4];
        for (int i = 0; i < n; i++) {
            sv[i][0] = br.readLine().trim();
            sv[i][1] = br.readLine().trim();
            sv[i][2] = br.readLine().trim();
            sv[i][3] = br.readLine().trim();
        }
        br.close();

        Arrays.sort(sv, (a, b) -> {
            String[] pa = a[1].split("\\s+");
            String[] pb = b[1].split("\\s+");
            int c = pa[pa.length - 1].compareTo(pb[pb.length - 1]);
            if (c != 0) return c;
            c = a[1].compareTo(b[1]);
            if (c != 0) return c;
            return a[0].compareTo(b[0]);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(sv[i][0]).append(' ').append(sv[i][1]).append(' ')
              .append(sv[i][2]).append(' ').append(sv[i][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

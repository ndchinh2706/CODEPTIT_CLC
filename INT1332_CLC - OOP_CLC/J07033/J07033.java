import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("SINHVIEN.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] sv = new String[n][4];
        for (int i = 0; i < n; i++) {
            sv[i][0] = br.readLine().trim();
            sv[i][1] = normalize(br.readLine().trim());
            sv[i][2] = br.readLine().trim();
            sv[i][3] = br.readLine().trim();
        }
        br.close();
        Arrays.sort(sv, (a, b) -> a[0].compareTo(b[0]));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(sv[i][0]).append(' ').append(sv[i][1]).append(' ')
              .append(sv[i][2]).append(' ').append(sv[i][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }

    static String normalize(String s) {
        String[] parts = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(Character.toUpperCase(parts[i].charAt(0)));
            sb.append(parts[i].substring(1).toLowerCase());
        }
        return sb.toString();
    }
}

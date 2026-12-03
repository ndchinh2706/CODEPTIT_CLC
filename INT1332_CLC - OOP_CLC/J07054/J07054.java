import java.io.*;
import java.util.*;

public class Main {
    static String normalize(String s) {
        String[] p = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < p.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(Character.toUpperCase(p[i].charAt(0)));
            sb.append(p[i].substring(1).toLowerCase());
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("BANGDIEM.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[] ma = new String[n];
        String[] ten = new String[n];
        double[] dtb = new double[n];
        for (int i = 0; i < n; i++) {
            ten[i] = normalize(br.readLine().trim());
            int d1 = Integer.parseInt(br.readLine().trim());
            int d2 = Integer.parseInt(br.readLine().trim());
            int d3 = Integer.parseInt(br.readLine().trim());
            ma[i] = String.format("SV%02d", i + 1);
            dtb[i] = (d1 * 3.0 + d2 * 3.0 + d3 * 2.0) / 8.0;
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            String fa = String.format("%.2f", dtb[a]);
            String fb = String.format("%.2f", dtb[b]);
            int c = fb.compareTo(fa);
            if (c != 0) return c;
            return ma[a].compareTo(ma[b]);
        });

        int[] hang = new int[n];
        hang[0] = 1;
        for (int i = 1; i < n; i++) {
            String prev = String.format("%.2f", dtb[idx[i - 1]]);
            String cur = String.format("%.2f", dtb[idx[i]]);
            hang[i] = prev.equals(cur) ? hang[i - 1] : i + 1;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(ma[j]).append(' ').append(ten[j]).append(' ')
              .append(String.format("%.2f", dtb[j])).append(' ').append(hang[i]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

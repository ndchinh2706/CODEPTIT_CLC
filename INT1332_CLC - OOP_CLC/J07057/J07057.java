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
        BufferedReader br = new BufferedReader(new FileReader("THISINH.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[] ma = new String[n];
        String[] ten = new String[n];
        double[] tong = new double[n];
        for (int i = 0; i < n; i++) {
            ten[i] = normalize(br.readLine().trim());
            double diem = Double.parseDouble(br.readLine().trim());
            String danToc = br.readLine().trim();
            int khuVuc = Integer.parseInt(br.readLine().trim());
            ma[i] = String.format("TS%02d", i + 1);
            double ut = 0;
            if (khuVuc == 1) ut += 1.5;
            else if (khuVuc == 2) ut += 1;
            if (!danToc.equalsIgnoreCase("Kinh")) ut += 1.5;
            tong[i] = diem + ut;
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            int c = Double.compare(tong[b], tong[a]);
            if (c != 0) return c;
            return ma[a].compareTo(ma[b]);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            String tt = tong[j] >= 20.5 ? "Do" : "Truot";
            sb.append(ma[j]).append(' ').append(ten[j]).append(' ')
              .append(String.format("%.1f", tong[j])).append(' ').append(tt);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

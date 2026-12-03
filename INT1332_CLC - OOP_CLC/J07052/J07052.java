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

    static String fmt(double d) {
        if (d == (long) d) return String.valueOf((long) d);
        return String.format("%.1f", d);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("THISINH.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] ts = new String[n][3];
        double[] diemXT = new double[n];
        double[] uutien = new double[n];
        for (int i = 0; i < n; i++) {
            String ma = br.readLine().trim();
            String ten = normalize(br.readLine().trim());
            double toan = Double.parseDouble(br.readLine().trim());
            double ly = Double.parseDouble(br.readLine().trim());
            double hoa = Double.parseDouble(br.readLine().trim());
            String kv = ma.substring(0, 3);
            double ut = 0;
            if (kv.equals("KV1")) ut = 0.5;
            else if (kv.equals("KV2")) ut = 1.0;
            else if (kv.equals("KV3")) ut = 2.5;
            uutien[i] = ut;
            diemXT[i] = toan * 2 + ly + hoa + ut;
            ts[i] = new String[]{ma, ten, fmt(ut)};
        }
        int chiTieu = Integer.parseInt(br.readLine().trim());
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            if (diemXT[a] != diemXT[b]) return Double.compare(diemXT[b], diemXT[a]);
            return ts[a][0].compareTo(ts[b][0]);
        });

        double diemChuan = diemXT[idx[Math.min(chiTieu - 1, n - 1)]];

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%.1f", diemChuan)).append('\n');
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            String tt = diemXT[j] >= diemChuan ? "TRUNG TUYEN" : "TRUOT";
            sb.append(ts[j][0]).append(' ').append(ts[j][1]).append(' ')
              .append(ts[j][2]).append(' ').append(fmt(diemXT[j]))
              .append(' ').append(tt);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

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
        double[] dtk = new double[n];
        for (int i = 0; i < n; i++) {
            ten[i] = normalize(br.readLine().trim());
            int lt = Integer.parseInt(br.readLine().trim());
            int th = Integer.parseInt(br.readLine().trim());
            int thi = Integer.parseInt(br.readLine().trim());
            ma[i] = String.format("SV%02d", i + 1);
            dtk[i] = lt * 0.25 + th * 0.35 + thi * 0.4;
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Double.compare(dtk[b], dtk[a]));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            String xl;
            if (dtk[j] >= 8) xl = "GIOI";
            else if (dtk[j] >= 6.5) xl = "KHA";
            else if (dtk[j] >= 5) xl = "TRUNG BINH";
            else xl = "KEM";
            sb.append(ma[j]).append(' ').append(ten[j]).append(' ')
              .append(String.format("%.2f", dtk[j])).append(' ').append(xl);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

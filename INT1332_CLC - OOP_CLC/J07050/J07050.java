import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("MATHANG.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] mh = new String[n][4];
        double[] ln = new double[n];
        for (int i = 0; i < n; i++) {
            String ten = br.readLine().trim();
            String nhom = br.readLine().trim();
            double giaMua = Double.parseDouble(br.readLine().trim());
            double giaBan = Double.parseDouble(br.readLine().trim());
            mh[i][0] = String.format("MH%02d", i + 1);
            mh[i][1] = ten;
            mh[i][2] = nhom;
            ln[i] = giaBan - giaMua;
            mh[i][3] = String.format("%.2f", ln[i]);
        }
        br.close();
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Double.compare(ln[b], ln[a]));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(mh[j][0]).append(' ').append(mh[j][1]).append(' ')
              .append(mh[j][2]).append(' ').append(mh[j][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

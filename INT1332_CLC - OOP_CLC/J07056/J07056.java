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
        BufferedReader br = new BufferedReader(new FileReader("KHACHHANG.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[] ma = new String[n];
        String[] ten = new String[n];
        long[] tienDM = new long[n];
        long[] tienVuot = new long[n];
        long[] vat = new long[n];
        long[] tong = new long[n];
        for (int i = 0; i < n; i++) {
            ten[i] = normalize(br.readLine().trim());
            String[] parts = br.readLine().trim().split("\\s+");
            char loai = parts[0].charAt(0);
            int dau = Integer.parseInt(parts[1]);
            int cuoi = Integer.parseInt(parts[2]);
            int soDien = cuoi - dau;
            int dinhMuc = loai == 'A' ? 100 : loai == 'B' ? 500 : 200;
            ma[i] = String.format("KH%02d", i + 1);

            if (soDien <= dinhMuc) {
                tienDM[i] = (long) soDien * 450;
                tienVuot[i] = 0;
            } else {
                tienDM[i] = (long) dinhMuc * 450;
                tienVuot[i] = (long) (soDien - dinhMuc) * 1000;
            }
            vat[i] = (long) (tienVuot[i] * 0.05);
            tong[i] = tienDM[i] + tienVuot[i] + vat[i];
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Long.compare(tong[b], tong[a]));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(ma[j]).append(' ').append(ten[j]).append(' ')
              .append(tienDM[j]).append(' ').append(tienVuot[j]).append(' ')
              .append(vat[j]).append(' ').append(tong[j]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

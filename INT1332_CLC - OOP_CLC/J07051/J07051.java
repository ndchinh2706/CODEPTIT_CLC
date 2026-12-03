import java.io.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
import java.util.*;

public class Main {
    static int[] giaTheoTang = {0, 25, 34, 50, 80};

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

    static LocalDate parseDate(String s) {
        String[] p = s.trim().split("/");
        int d = Integer.parseInt(p[0]);
        int m = Integer.parseInt(p[1]);
        int y = Integer.parseInt(p[2]);
        return LocalDate.of(y, m, d);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("KHACHHANG.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] kh = new String[n][5];
        long[] tongTien = new long[n];
        for (int i = 0; i < n; i++) {
            String ten = normalize(br.readLine().trim());
            String phong = br.readLine().trim();
            LocalDate d1 = parseDate(br.readLine().trim());
            LocalDate d2 = parseDate(br.readLine().trim());
            int dichVu = Integer.parseInt(br.readLine().trim());
            int tang = phong.charAt(0) - '0';
            long soNgay = ChronoUnit.DAYS.between(d1, d2) + 1;
            long thanhTien = soNgay * giaTheoTang[tang] + dichVu;
            String ma = String.format("KH%02d", i + 1);
            kh[i] = new String[]{ma, ten, phong, String.valueOf(soNgay), String.valueOf(thanhTien)};
            tongTien[i] = thanhTien;
        }
        br.close();
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Long.compare(tongTien[b], tongTien[a]));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(kh[j][0]).append(' ').append(kh[j][1]).append(' ')
              .append(kh[j][2]).append(' ').append(kh[j][3]).append(' ').append(kh[j][4]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

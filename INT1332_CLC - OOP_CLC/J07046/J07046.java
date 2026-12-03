import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("KHACH.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] kh = new String[n][4];
        int[] days = new int[n];
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = 0; i < n; i++) {
            String ten = br.readLine().trim();
            String phong = br.readLine().trim();
            String ngayDen = br.readLine().trim();
            String ngayDi = br.readLine().trim();
            String ma = String.format("KH%02d", i + 1);
            LocalDate d1 = LocalDate.parse(ngayDen, fmt);
            LocalDate d2 = LocalDate.parse(ngayDi, fmt);
            int d = (int) java.time.temporal.ChronoUnit.DAYS.between(d1, d2);
            kh[i] = new String[]{ma, ten, phong, String.valueOf(d)};
            days[i] = d;
        }
        br.close();
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> days[b] - days[a]);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(kh[j][0]).append(' ').append(kh[j][1]).append(' ')
              .append(kh[j][2]).append(' ').append(kh[j][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

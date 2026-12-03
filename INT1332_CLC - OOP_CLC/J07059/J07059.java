import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("CATHI.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[][] ca = new String[n][4];
        LocalDateTime[] dt = new LocalDateTime[n];
        DateTimeFormatter fmtDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = 0; i < n; i++) {
            String ngay = br.readLine().trim();
            String gio = br.readLine().trim();
            String phong = br.readLine().trim();
            ca[i][0] = String.format("C%03d", i + 1);
            ca[i][1] = ngay;
            ca[i][2] = gio;
            ca[i][3] = phong;
            LocalDate d = LocalDate.parse(ngay, fmtDate);
            String[] hp = gio.split(":");
            dt[i] = d.atTime(Integer.parseInt(hp[0]), Integer.parseInt(hp[1]));
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            int c = dt[a].compareTo(dt[b]);
            if (c != 0) return c;
            return ca[a][0].compareTo(ca[b][0]);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(ca[j][0]).append(' ').append(ca[j][1]).append(' ')
              .append(ca[j][2]).append(' ').append(ca[j][3]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

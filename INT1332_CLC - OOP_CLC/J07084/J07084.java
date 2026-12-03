import java.io.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("ONLINE.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[] ten = new String[n];
        long[] phut = new long[n];
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        for (int i = 0; i < n; i++) {
            ten[i] = br.readLine().trim();
            LocalDateTime start = LocalDateTime.parse(br.readLine().trim(), fmt);
            LocalDateTime end = LocalDateTime.parse(br.readLine().trim(), fmt);
            phut[i] = ChronoUnit.MINUTES.between(start, end);
        }
        br.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            if (phut[a] != phut[b]) return Long.compare(phut[b], phut[a]);
            return ten[a].compareTo(ten[b]);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int j = idx[i];
            sb.append(ten[j]).append(' ').append(phut[j]);
            if (i < n - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

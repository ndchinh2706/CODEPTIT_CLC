import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("DANHSACH.in"));
        int n = Integer.parseInt(br.readLine().trim());
        String[] names = new String[n];
        String[][] parts = new String[n][];
        for (int i = 0; i < n; i++) {
            names[i] = br.readLine().trim();
            parts[i] = names[i].split("\\s+");
        }
        int m = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int q = 0; q < m; q++) {
            String vietTat = br.readLine().trim();
            String[] vt = vietTat.split("\\.");
            List<String> matched = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (parts[i].length != vt.length) continue;
                boolean ok = true;
                for (int j = 0; j < vt.length; j++) {
                    if (!vt[j].equals("*") && !vt[j].equals(String.valueOf(parts[i][j].charAt(0)))) {
                        ok = false;
                        break;
                    }
                }
                if (ok) matched.add(names[i]);
            }
            matched.sort((a, b) -> {
                String[] pa = a.split("\\s+");
                String[] pb = b.split("\\s+");
                String tenA = pa[pa.length - 1];
                String tenB = pb[pb.length - 1];
                int c = tenA.compareTo(tenB);
                if (c != 0) return c;
                return a.compareTo(b);
            });
            for (String s : matched) {
                sb.append(s).append('\n');
            }
        }
        br.close();
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n')
            sb.setLength(sb.length() - 1);
        System.out.print(sb);
    }
}

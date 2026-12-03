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
        BufferedReader br = new BufferedReader(new FileReader("DANHSACH.in"));
        List<String> list = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) list.add(normalize(line));
        }
        br.close();

        list.sort((a, b) -> {
            String[] pa = a.split("\\s+");
            String[] pb = b.split("\\s+");
            String tenA = pa[pa.length - 1];
            String tenB = pb[pb.length - 1];
            int c = tenA.compareTo(tenB);
            if (c != 0) return c;
            return a.compareTo(b);
        });

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append('\n');
        }
        System.out.print(sb);
    }
}

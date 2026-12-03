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

    static String fmtScore(double d) {
        if (d == (long) d) return String.valueOf((long) d);
        return String.valueOf(d);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("SINHVIEN.in"));
        int nSv = Integer.parseInt(br.readLine().trim());
        Map<String, String[]> svMap = new HashMap<>();
        for (int i = 0; i < nSv; i++) {
            String ma = br.readLine().trim();
            String ten = normalize(br.readLine().trim());
            String lop = br.readLine().trim();
            br.readLine();
            svMap.put(ma, new String[]{ten, lop});
        }
        br.close();

        br = new BufferedReader(new FileReader("MONHOC.in"));
        int nMh = Integer.parseInt(br.readLine().trim());
        Map<String, String> mhTen = new HashMap<>();
        for (int i = 0; i < nMh; i++) {
            String ma = br.readLine().trim();
            String ten = br.readLine().trim();
            br.readLine();
            mhTen.put(ma, ten);
        }
        br.close();

        br = new BufferedReader(new FileReader("BANGDIEM.in"));
        int nBd = Integer.parseInt(br.readLine().trim());
        List<String[]> allDiem = new ArrayList<>();
        for (int i = 0; i < nBd; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            allDiem.add(parts);
        }
        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            String lop = br.readLine().trim();
            out.append("BANG DIEM lop ").append(lop).append(":\n");
            List<String[]> ds = new ArrayList<>();
            for (String[] d : allDiem) {
                String[] sv = svMap.get(d[0]);
                if (sv != null && sv[1].equals(lop)) {
                    ds.add(d);
                }
            }
            ds.sort((a, b) -> {
                int c = a[1].compareTo(b[1]);
                if (c != 0) return c;
                return a[0].compareTo(b[0]);
            });
            for (String[] d : ds) {
                String[] sv = svMap.get(d[0]);
                double score = Double.parseDouble(d[2]);
                out.append(d[0]).append(' ').append(sv[0]).append(' ')
                   .append(d[1]).append(' ').append(mhTen.get(d[1])).append(' ')
                   .append(fmtScore(score)).append('\n');
            }
        }
        br.close();
        if (out.length() > 0 && out.charAt(out.length() - 1) == '\n')
            out.setLength(out.length() - 1);
        System.out.print(out);
    }
}

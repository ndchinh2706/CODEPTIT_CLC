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
            String email = br.readLine().trim();
            svMap.put(ma, new String[]{ten, lop, email});
        }
        br.close();

        br = new BufferedReader(new FileReader("MONHOC.in"));
        int nMh = Integer.parseInt(br.readLine().trim());
        Map<String, String[]> mhMap = new HashMap<>();
        for (int i = 0; i < nMh; i++) {
            String ma = br.readLine().trim();
            String ten = br.readLine().trim();
            String tc = br.readLine().trim();
            mhMap.put(ma, new String[]{ten, tc});
        }
        br.close();

        br = new BufferedReader(new FileReader("BANGDIEM.in"));
        int nBd = Integer.parseInt(br.readLine().trim());
        Map<String, List<String[]>> diemByMon = new HashMap<>();
        for (int i = 0; i < nBd; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            String maSv = parts[0], maMon = parts[1];
            String diem = parts[2];
            diemByMon.computeIfAbsent(maMon, k -> new ArrayList<>()).add(new String[]{maSv, diem});
        }
        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            String maMon = br.readLine().trim();
            String[] mon = mhMap.get(maMon);
            out.append("BANG DIEM MON ").append(mon[0]).append(":\n");
            List<String[]> ds = diemByMon.getOrDefault(maMon, new ArrayList<>());
            ds.sort((a, b) -> {
                double da = Double.parseDouble(a[1]), db = Double.parseDouble(b[1]);
                if (da != db) return Double.compare(db, da);
                return a[0].compareTo(b[0]);
            });
            for (String[] d : ds) {
                String[] sv = svMap.get(d[0]);
                double score = Double.parseDouble(d[1]);
                out.append(d[0]).append(' ').append(sv[0]).append(' ').append(sv[1])
                   .append(' ').append(fmtScore(score)).append('\n');
            }
        }
        br.close();
        if (out.length() > 0 && out.charAt(out.length() - 1) == '\n')
            out.setLength(out.length() - 1);
        System.out.print(out);
    }
}

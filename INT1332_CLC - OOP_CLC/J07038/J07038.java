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

        br = new BufferedReader(new FileReader("DN.in"));
        int nDn = Integer.parseInt(br.readLine().trim());
        Map<String, String> dnTen = new HashMap<>();
        Map<String, Integer> dnMax = new HashMap<>();
        for (int i = 0; i < nDn; i++) {
            String ma = br.readLine().trim();
            String ten = br.readLine().trim();
            int max = Integer.parseInt(br.readLine().trim());
            dnTen.put(ma, ten);
            dnMax.put(ma, max);
        }
        br.close();

        br = new BufferedReader(new FileReader("THUCTAP.in"));
        int nTt = Integer.parseInt(br.readLine().trim());
        Map<String, List<String>> regByDn = new HashMap<>();
        for (int i = 0; i < nTt; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            regByDn.computeIfAbsent(parts[1], k -> new ArrayList<>()).add(parts[0]);
        }
        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            String maDn = br.readLine().trim();
            out.append("DANH SACH THUC TAP TAI ").append(dnTen.get(maDn)).append(":\n");
            List<String> ds = regByDn.getOrDefault(maDn, new ArrayList<>());
            Collections.sort(ds);
            int limit = dnMax.get(maDn);
            for (int j = 0; j < Math.min(ds.size(), limit); j++) {
                String maSv = ds.get(j);
                String[] sv = svMap.get(maSv);
                out.append(maSv).append(' ').append(sv[0]).append(' ').append(sv[1]).append('\n');
            }
        }
        br.close();
        if (out.length() > 0 && out.charAt(out.length() - 1) == '\n')
            out.setLength(out.length() - 1);
        System.out.print(out);
    }
}

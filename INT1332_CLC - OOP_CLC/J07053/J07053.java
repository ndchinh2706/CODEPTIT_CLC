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
        BufferedReader br = new BufferedReader(new FileReader("XETTUYEN.in"));
        int n = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String ten = normalize(br.readLine().trim());
            String ngaySinh = br.readLine().trim();
            double lt = Double.parseDouble(br.readLine().trim());
            double th = Double.parseDouble(br.readLine().trim());

            String[] dp = ngaySinh.split("/");
            int namSinh = Integer.parseInt(dp[2]);
            int tuoi = 2021 - namSinh;

            double bonus = 0;
            if (lt >= 8 && th >= 8) bonus = 1;
            else if (lt >= 7.5 && th >= 7.5) bonus = 0.5;

            double avg = (lt + th) / 2.0;
            int diem = (int) Math.round(avg + bonus);
            if (diem > 10) diem = 10;

            String xl;
            if (diem < 5) xl = "Truot";
            else if (diem <= 6) xl = "Trung binh";
            else if (diem == 7) xl = "Kha";
            else if (diem == 8) xl = "Gioi";
            else xl = "Xuat sac";

            String ma = String.format("PH%02d", i + 1);
            sb.append(ma).append(' ').append(ten).append(' ')
              .append(tuoi).append(' ').append(diem).append(' ').append(xl);
            if (i < n - 1) sb.append('\n');
        }
        br.close();
        System.out.print(sb);
    }
}

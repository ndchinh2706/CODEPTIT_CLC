import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("STRING.in"));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String s1 = br.readLine().trim();
            String s2 = br.readLine().trim();
            int n = s1.length(), m = s2.length();
            int[] fail = new int[m];
            for (int i = 1; i < m; i++) {
                int j = fail[i - 1];
                while (j > 0 && s2.charAt(i) != s2.charAt(j)) j = fail[j - 1];
                if (s2.charAt(i) == s2.charAt(j)) j++;
                fail[i] = j;
            }
            List<Integer> pos = new ArrayList<>();
            int j = 0;
            for (int i = 0; i < n; i++) {
                while (j > 0 && s1.charAt(i) != s2.charAt(j)) j = fail[j - 1];
                if (s1.charAt(i) == s2.charAt(j)) j++;
                if (j == m) {
                    pos.add(i - m + 2);
                    j = fail[j - 1];
                }
            }
            if (!pos.isEmpty()) {
                StringBuilder line = new StringBuilder();
                for (int i = 0; i < pos.size(); i++) {
                    if (i > 0) line.append(' ');
                    line.append(pos.get(i));
                }
                out.append(line).append('\n');
            }
        }
        br.close();
        if (out.length() > 0 && out.charAt(out.length() - 1) == '\n')
            out.setLength(out.length() - 1);
        System.out.print(out);
    }
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			StringBuilder s=new StringBuilder();
			while(st.hasMoreTokens()){
				String w=st.nextToken().toLowerCase();
				if(s.length()>0)
					s.append(" ");
				s.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
			}
			o.append(s).append("\n");
		}
		System.out.print(o);
	}
}

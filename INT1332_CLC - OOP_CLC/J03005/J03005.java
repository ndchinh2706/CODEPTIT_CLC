import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String ln=br.readLine();
		while(ln.trim().isEmpty())
			ln=br.readLine();
		int t=Integer.parseInt(ln.trim());
		StringBuilder o=new StringBuilder();
		while(t>0&&(ln=br.readLine())!=null){
			StringTokenizer st=new StringTokenizer(ln);
			if(!st.hasMoreTokens())
				continue;
			t--;
			String h=st.nextToken().toUpperCase();
			StringBuilder s=new StringBuilder();
			while(st.hasMoreTokens()){
				String w=st.nextToken().toLowerCase();
				if(s.length()>0)
					s.append(" ");
				s.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
			}
			o.append(s).append(", ").append(h).append("\n");
		}
		System.out.print(o);
	}
}

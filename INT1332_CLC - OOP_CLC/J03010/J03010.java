import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String ln=br.readLine();
		while(ln.trim().isEmpty())
			ln=br.readLine();
		int t=Integer.parseInt(ln.trim());
		HashMap<String,Integer> m=new HashMap<String,Integer>();
		StringBuilder o=new StringBuilder();
		while(t>0&&(ln=br.readLine())!=null){
			String[] w=ln.trim().toLowerCase().split("\\s+");
			if(w[0].isEmpty())
				continue;
			t--;
			String s=w[w.length-1];
			for(int i=0;i<w.length-1;i++)
				s+=w[i].charAt(0);
			int c=m.containsKey(s)?m.get(s)+1:1;
			m.put(s,c);
			o.append(s).append(c>1?String.valueOf(c):"").append("@ptit.edu.vn\n");
		}
		System.out.print(o);
	}
}

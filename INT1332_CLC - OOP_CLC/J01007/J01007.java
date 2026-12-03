import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		HashSet<Long> s=new HashSet<Long>();
		long x=0,y=1;
		s.add(x);
		while(y>0){
			s.add(y);
			long z=x+y;
			x=y;
			y=z;
		}
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String l=br.readLine();
			while(l!=null&&l.trim().isEmpty())
				l=br.readLine();
			o.append(s.contains(Long.parseLong(l.trim()))?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

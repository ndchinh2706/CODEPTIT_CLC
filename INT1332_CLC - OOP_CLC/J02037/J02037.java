import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine();
			if(s.trim().isEmpty()){
				t++;
				continue;
			}
			StringTokenizer st=new StringTokenizer(s);
			int c=0,l=0;
			while(st.hasMoreTokens()){
				if(Integer.parseInt(st.nextToken())%2==0)
					c++;
				else
					l++;
			}
			boolean f=(c+l)%2==0?c>l:l>c;
			o.append(f?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

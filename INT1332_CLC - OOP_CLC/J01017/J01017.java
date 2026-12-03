import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringBuilder b=new StringBuilder();
		String l;
		while((l=br.readLine())!=null)
			b.append(l).append(" ");
		StringTokenizer st=new StringTokenizer(b.toString());
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=st.nextToken();
			boolean k=true;
			for(int i=1;i<s.length();i++)
				if(Math.abs(s.charAt(i)-s.charAt(i-1))!=1)
					k=false;
			o.append(k?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

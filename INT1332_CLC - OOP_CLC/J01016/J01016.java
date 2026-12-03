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
		StringBuilder o=new StringBuilder();
		while(st.hasMoreTokens()){
			String s=st.nextToken();
			int c=0;
			for(int i=0;i<s.length();i++)
				if(s.charAt(i)=='4'||s.charAt(i)=='7')
					c++;
			o.append(c==4||c==7?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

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
			long x=Long.parseLong(st.nextToken()),y=Long.parseLong(st.nextToken());
			if(x==0&&y==0)
				break;
			long m=1000000007,r=1;
			x%=m;
			while(y>0){
				if((y&1)==1)
					r=r*x%m;
				x=x*x%m;
				y>>=1;
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

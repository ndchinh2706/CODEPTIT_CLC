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
			long n=Long.parseLong(st.nextToken());
			if(n==0){
				o.append("Impossible\n");
				continue;
			}
			int m=0;
			long k=0;
			for(long i=1;m!=1023;i++){
				k=n*i;
				long x=k;
				while(x>0){
					m|=1<<(int)(x%10);
					x/=10;
				}
			}
			o.append(k).append("\n");
		}
		System.out.print(o);
	}
}

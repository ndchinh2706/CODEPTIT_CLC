import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(new String(br.readLine()));
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			long n=Long.parseLong(br.readLine().trim());
			long m=2;
			for(long i=2;i*i<=n;i++)
				while(n%i==0){
					m=i;
					n/=i;
				}
			if(n>1)
				m=n;
			o.append(m).append("\n");
		}
		System.out.print(o);
	}
}

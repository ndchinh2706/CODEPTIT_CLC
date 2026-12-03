import java.util.*;
import java.io.*;
public class Main{
	static long[] f=new long[95];
	public static void main(String[] a) throws IOException{
		f[1]=1;
		f[2]=1;
		for(int i=3;i<93;i++)
			f[i]=f[i-1]+f[i-2];
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringBuilder b=new StringBuilder();
		String l;
		while((l=br.readLine())!=null)
			b.append(l).append(" ");
		StringTokenizer st=new StringTokenizer(b.toString());
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=Integer.parseInt(st.nextToken());
			long k=Long.parseLong(st.nextToken());
			while(n>2){
				if(k<=f[n-2])
					n-=2;
				else{
					k-=f[n-2];
					n--;
				}
			}
			o.append(n==1?"0":"1").append("\n");
		}
		System.out.print(o);
	}
}

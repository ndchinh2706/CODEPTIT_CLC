import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		StreamTokenizer st=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		st.nextToken();
		int t=(int)st.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			st.nextToken();
			int n=(int)st.nval;
			long[] h=new long[n+1];
			for(int i=0;i<n;i++){
				st.nextToken();
				h[i]=(long)st.nval;
			}
			int[] k=new int[n+1];
			int p=0;
			long r=0;
			for(int i=0;i<=n;i++){
				while(p>0&&h[k[p-1]]>=h[i]){
					long x=h[k[--p]];
					int l=p==0?-1:k[p-1];
					r=Math.max(r,x*(i-l-1));
				}
				k[p++]=i;
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

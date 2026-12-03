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
			long[] a=new long[n],r=new long[n];
			for(int i=0;i<n;i++){
				st.nextToken();
				a[i]=(long)st.nval;
			}
			int[] k=new int[n];
			int p=0;
			for(int i=n-1;i>=0;i--){
				while(p>0&&a[k[p-1]]<=a[i])
					p--;
				r[i]=p==0?-1:a[k[p-1]];
				k[p++]=i;
			}
			for(int i=0;i<n;i++)
				o.append(i>0?" ":"").append(r[i]);
			o.append("\n");
		}
		System.out.print(o);
	}
}

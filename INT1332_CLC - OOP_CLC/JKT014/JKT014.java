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
			int[] a=new int[n],k=new int[n];
			int p=0;
			for(int i=0;i<n;i++){
				st.nextToken();
				a[i]=(int)st.nval;
				while(p>0&&a[k[p-1]]<=a[i])
					p--;
				o.append(i>0?" ":"").append(p==0?i+1:i-k[p-1]);
				k[p++]=i;
			}
			o.append("\n");
		}
		System.out.print(o);
	}
}

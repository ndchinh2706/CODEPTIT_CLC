import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringBuilder b=new StringBuilder();
		String ln;
		while((ln=br.readLine())!=null)
			b.append(ln).append(" ");
		StringTokenizer st=new StringTokenizer(b.toString());
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=Integer.parseInt(st.nextToken());
			long k=Long.parseLong(st.nextToken());
			long[] v=new long[n];
			for(int i=0;i<n;i++)
				v[i]=Long.parseLong(st.nextToken());
			long s=0;
			int l=0;
			boolean f=false;
			for(int r=0;r<n&&!f;r++){
				s+=v[r];
				while(s>k&&l<=r)
					s-=v[l++];
				if(s==k&&l<=r)
					f=true;
			}
			o.append(f?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

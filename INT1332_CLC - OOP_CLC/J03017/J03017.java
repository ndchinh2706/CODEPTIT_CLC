import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			int n=s.length(),k=0,r=0;
			int[] st=new int[n+1];
			for(int i=0;i<n;i++){
				st[k++]=i;
				while(k>=3&&s.charAt(st[k-3])=='1'&&s.charAt(st[k-2])=='0'&&s.charAt(st[k-1])=='0')
					k-=3;
			}
			st[k]=n;
			int p=-1;
			for(int i=0;i<=k;i++){
				r=Math.max(r,st[i]-p-1);
				p=st[i];
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

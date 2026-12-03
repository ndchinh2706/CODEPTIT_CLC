import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		int[] v=new int[n];
		for(int i=0;i<n;i++){
			in.nextToken();
			v[i]=(int)in.nval;
		}
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			int x=v[i],j=i-1;
			while(j>=0&&v[j]>x){
				v[j+1]=v[j];
				j--;
			}
			v[j+1]=x;
			o.append("Buoc ").append(i).append(":");
			for(int k=0;k<=i;k++)
				o.append(" ").append(v[k]);
			o.append("\n");
		}
		System.out.print(o);
	}
}

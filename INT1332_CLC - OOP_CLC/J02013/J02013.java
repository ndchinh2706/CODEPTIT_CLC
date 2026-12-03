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
		for(int i=0;i<n-1;i++){
			boolean s=false;
			for(int j=0;j<n-1-i;j++)
				if(v[j]>v[j+1]){
					int x=v[j];
					v[j]=v[j+1];
					v[j+1]=x;
					s=true;
				}
			if(!s)
				break;
			o.append("Buoc ").append(i+1).append(":");
			for(int j=0;j<n;j++)
				o.append(" ").append(v[j]);
			o.append("\n");
		}
		System.out.print(o);
	}
}

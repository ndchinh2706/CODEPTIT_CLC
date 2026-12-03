import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		while(t-->0){
			in.nextToken();
			int n=(int)in.nval;
			int[] v=new int[n];
			long s=0;
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(int)in.nval;
				s+=v[i];
			}
			long l=0;
			int r=-1;
			for(int i=0;i<n;i++){
				if(l==s-l-v[i]){
					r=i+1;
					break;
				}
				l+=v[i];
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

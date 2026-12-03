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
			long[] v=new long[n];
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(long)in.nval;
				v[i]*=v[i];
			}
			Arrays.sort(v);
			boolean f=false;
			for(int k=n-1;k>=2&&!f;k--){
				int i=0,j=k-1;
				while(i<j){
					long s=v[i]+v[j];
					if(s==v[k]){
						f=true;
						break;
					}
					if(s<v[k])
						i++;
					else
						j--;
				}
			}
			o.append(f?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

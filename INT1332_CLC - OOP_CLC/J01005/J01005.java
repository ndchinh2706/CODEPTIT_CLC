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
			in.nextToken();
			double h=in.nval;
			for(int i=1;i<n;i++){
				if(i>1)
					o.append(" ");
				o.append(String.format(Locale.US,"%.6f",h*Math.sqrt((double)i/n)));
			}
			o.append("\n");
		}
		System.out.print(o);
	}
}

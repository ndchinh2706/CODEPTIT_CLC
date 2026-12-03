import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval;
		StringBuilder o=new StringBuilder();
		for(int i=1;i<=n;i++){
			o.append("List(").append(i).append(") =");
			for(int j=1;j<=n;j++){
				in.nextToken();
				if((int)in.nval==1)
					o.append(" ").append(j);
			}
			o.append("\n");
		}
		System.out.print(o);
	}
}

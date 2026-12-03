import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int n=(int)in.nval,c=0;
		for(int i=0;i<n;i++){
			int s=0;
			for(int j=0;j<3;j++){
				in.nextToken();
				s+=(int)in.nval;
			}
			if(s>=2)
				c++;
		}
		System.out.println(c);
	}
}

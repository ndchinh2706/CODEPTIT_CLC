import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		StreamTokenizer st=new StreamTokenizer(new BufferedReader(new FileReader("DATA.in")));
		int[] c=new int[1000];
		while(st.nextToken()!=StreamTokenizer.TT_EOF)
			c[(int)st.nval]++;
		StringBuilder o=new StringBuilder();
		for(int i=0;i<1000;i++)
			if(c[i]>0)
				o.append(i).append(" ").append(c[i]).append("\n");
		System.out.print(o);
	}
}

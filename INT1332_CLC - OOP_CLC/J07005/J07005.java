import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		DataInputStream in=new DataInputStream(new BufferedInputStream(new FileInputStream("DATA.IN")));
		int[] c=new int[1000];
		for(int i=0;i<100000;i++)
			c[in.readInt()]++;
		StringBuilder o=new StringBuilder();
		for(int i=0;i<1000;i++)
			if(c[i]>0)
				o.append(i).append(" ").append(c[i]).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("DATA.in"));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		int[] c=new int[1000];
		for(int x:a)
			c[x]++;
		StringBuilder o=new StringBuilder();
		for(int i=0;i<1000;i++)
			if(c[i]>0)
				o.append(i).append(" ").append(c[i]).append("\n");
		System.out.print(o);
	}
}

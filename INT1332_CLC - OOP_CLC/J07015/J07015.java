import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		int[] c=new int[10000];
		for(int x:a)
			c[x]++;
		boolean[] p=new boolean[10000];
		Arrays.fill(p,true);
		p[0]=p[1]=false;
		for(int i=2;i*i<10000;i++)
			if(p[i])
				for(int j=i*i;j<10000;j+=i)
					p[j]=false;
		StringBuilder o=new StringBuilder();
		for(int i=2;i<10000;i++)
			if(p[i]&&c[i]>0)
				o.append(i).append(" ").append(c[i]).append("\n");
		System.out.print(o);
	}
}

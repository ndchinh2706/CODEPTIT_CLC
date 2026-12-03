import java.util.*;
import java.io.*;
public class Main{
	static int[] doc(String f) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new BufferedInputStream(new FileInputStream(f)));
		ArrayList<Integer> a=(ArrayList<Integer>)in.readObject();
		int[] c=new int[1000001];
		for(int x:a)
			c[x]++;
		return c;
	}
	static boolean ok(int x){
		String s=""+x;
		if(s.length()<3||s.length()%2==0)
			return false;
		for(char ch:s.toCharArray())
			if((ch-'0')%2==0)
				return false;
		return new StringBuilder(s).reverse().toString().equals(s);
	}
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		int[] a=doc("DATA1.in"),b=doc("DATA2.in");
		StringBuilder o=new StringBuilder();
		int k=0;
		for(int i=100;i<=1000000&&k<10;i++)
			if(a[i]>0&&b[i]>0&&ok(i)){
				o.append(i).append(" ").append(a[i]+b[i]).append("\n");
				k++;
			}
		System.out.print(o);
	}
}

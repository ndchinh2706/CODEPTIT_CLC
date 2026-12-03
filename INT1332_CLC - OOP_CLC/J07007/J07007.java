import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("VANBAN.in"));
		TreeSet<String> t=new TreeSet<String>();
		while(sc.hasNext())
			t.add(sc.next().toLowerCase());
		StringBuilder o=new StringBuilder();
		for(String s:t)
			o.append(s).append("\n");
		System.out.print(o);
	}
}

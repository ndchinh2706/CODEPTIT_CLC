import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		LinkedHashMap<String,Integer> m=new LinkedHashMap<String,Integer>();
		int mx=0;
		while(sc.hasNext()){
			String s=sc.next();
			if(!new StringBuilder(s).reverse().toString().equals(s))
				continue;
			m.put(s,m.containsKey(s)?m.get(s)+1:1);
			mx=Math.max(mx,s.length());
		}
		StringBuilder o=new StringBuilder();
		for(Map.Entry<String,Integer> e:m.entrySet())
			if(e.getKey().length()==mx)
				o.append(e.getKey()).append(" ").append(e.getValue()).append("\n");
		System.out.print(o);
	}
}

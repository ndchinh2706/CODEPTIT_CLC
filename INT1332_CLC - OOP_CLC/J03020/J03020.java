import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		LinkedHashMap<String,Integer> m=new LinkedHashMap<String,Integer>();
		int b=0;
		while(sc.hasNext()){
			String s=sc.next();
			if(!new StringBuilder(s).reverse().toString().equals(s))
				continue;
			b=Math.max(b,s.length());
			m.put(s,m.containsKey(s)?m.get(s)+1:1);
		}
		StringBuilder o=new StringBuilder();
		for(Map.Entry<String,Integer> e:m.entrySet())
			if(e.getKey().length()==b)
				o.append(e.getKey()).append(" ").append(e.getValue()).append("\n");
		System.out.print(o);
	}
}

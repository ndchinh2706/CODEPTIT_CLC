import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		LinkedHashMap<String,Integer> m=new LinkedHashMap<String,Integer>();
		while(sc.hasNext()){
			String s=sc.next();
			boolean ok=true;
			for(int i=1;i<s.length();i++)
				if(s.charAt(i)<s.charAt(i-1))
					ok=false;
			if(ok)
				m.put(s,m.containsKey(s)?m.get(s)+1:1);
		}
		ArrayList<Map.Entry<String,Integer>> a=new ArrayList<Map.Entry<String,Integer>>(m.entrySet());
		Collections.sort(a,new Comparator<Map.Entry<String,Integer>>(){
			public int compare(Map.Entry<String,Integer> x,Map.Entry<String,Integer> y){
				return y.getValue()-x.getValue();
			}
		});
		StringBuilder o=new StringBuilder();
		for(Map.Entry<String,Integer> e:a)
			o.append(e.getKey()).append(" ").append(e.getValue()).append("\n");
		System.out.print(o);
	}
}

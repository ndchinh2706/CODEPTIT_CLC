import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("DATA.in"));
		ArrayList<String> l=(ArrayList<String>)in.readObject();
		HashMap<String,Integer> m=new HashMap<String,Integer>();
		for(String s:l)
			for(String w:s.trim().toLowerCase().replaceAll("[^a-z0-9]+"," ").split("\\s+"))
				if(!w.isEmpty())
					m.put(w,m.containsKey(w)?m.get(w)+1:1);
		ArrayList<Map.Entry<String,Integer>> a=new ArrayList<Map.Entry<String,Integer>>(m.entrySet());
		Collections.sort(a,new Comparator<Map.Entry<String,Integer>>(){
			public int compare(Map.Entry<String,Integer> x,Map.Entry<String,Integer> y){
				int c=y.getValue()-x.getValue();
				return c!=0?c:x.getKey().compareTo(y.getKey());
			}
		});
		StringBuilder o=new StringBuilder();
		for(Map.Entry<String,Integer> x:a)
			o.append(x.getKey()).append(" ").append(x.getValue()).append("\n");
		System.out.print(o);
	}
}

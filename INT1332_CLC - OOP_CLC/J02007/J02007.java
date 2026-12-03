import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		StreamTokenizer in=new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		in.nextToken();
		int t=(int)in.nval;
		StringBuilder o=new StringBuilder();
		for(int k=1;k<=t;k++){
			in.nextToken();
			int n=(int)in.nval;
			int[] v=new int[n];
			LinkedHashMap<Integer,Integer> m=new LinkedHashMap<Integer,Integer>();
			for(int i=0;i<n;i++){
				in.nextToken();
				v[i]=(int)in.nval;
				Integer c=m.get(v[i]);
				m.put(v[i],c==null?1:c+1);
			}
			o.append("Test ").append(k).append(":\n");
			for(Map.Entry<Integer,Integer> e:m.entrySet())
				o.append(e.getKey()).append(" xuat hien ").append(e.getValue()).append(" lan\n");
		}
		System.out.print(o);
	}
}

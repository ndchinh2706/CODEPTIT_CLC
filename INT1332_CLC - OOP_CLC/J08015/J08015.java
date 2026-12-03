import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringBuilder b=new StringBuilder();
		String l;
		while((l=br.readLine())!=null)
			b.append(l).append(" ");
		StringTokenizer st=new StringTokenizer(b.toString());
		int t=Integer.parseInt(st.nextToken());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=Integer.parseInt(st.nextToken());
			long k=Long.parseLong(st.nextToken()),r=0;
			HashMap<Long,Integer> m=new HashMap<Long,Integer>();
			for(int i=0;i<n;i++){
				long x=Long.parseLong(st.nextToken());
				Integer c=m.get(k-x);
				if(c!=null)
					r+=c;
				m.put(x,m.containsKey(x)?m.get(x)+1:1);
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

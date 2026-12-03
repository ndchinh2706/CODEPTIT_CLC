import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,String> mon=new HashMap<String,String>(),gv=new HashMap<String,String>();
		for(int i=0;i<n;i++){
			String s=br.readLine().trim();
			int k=s.indexOf(' ');
			mon.put(s.substring(0,k),s.substring(k+1).trim());
		}
		int m=Integer.parseInt(br.readLine().trim());
		for(int i=0;i<m;i++){
			String s=br.readLine().trim();
			int k=s.indexOf(' ');
			gv.put(s.substring(0,k),s.substring(k+1).trim());
		}
		int q=Integer.parseInt(br.readLine().trim());
		String[][] l=new String[q][];
		for(int i=0;i<q;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			l[i]=new String[]{st.nextToken(),st.nextToken(),st.nextToken()};
		}
		String g=br.readLine().trim();
		StringBuilder o=new StringBuilder("Giang vien: "+gv.get(g)+"\n");
		double t=0;
		for(String[] x:l)
			if(x[0].equals(g)){
				double d=Double.parseDouble(x[2]);
				t+=d;
				o.append(mon.get(x[1])).append(" ").append(d).append("\n");
			}
		o.append("Tong: ").append(String.format(Locale.US,"%.2f",t)).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String l=br.readLine();
			if(l.trim().isEmpty()){
				t++;
				continue;
			}
			StringTokenizer st=new StringTokenizer(l);
			while(st.hasMoreTokens())
				o.append(new StringBuilder(st.nextToken()).reverse()).append(st.hasMoreTokens()?" ":"");
			o.append("\n");
		}
		System.out.print(o);
	}
}

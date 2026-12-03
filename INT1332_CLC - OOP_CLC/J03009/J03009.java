import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			TreeSet<String> x=new TreeSet<String>(Arrays.asList(br.readLine().trim().split("\\s+")));
			x.removeAll(Arrays.asList(br.readLine().trim().split("\\s+")));
			x.remove("");
			for(String w:x)
				o.append(w).append(" ");
			o.append("\n");
		}
		System.out.print(o);
	}
}

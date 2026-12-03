import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringBuilder b=new StringBuilder();
		String ln;
		while((ln=br.readLine())!=null)
			b.append(ln).append(" ");
		StringBuilder o=new StringBuilder();
		for(String p:b.toString().split("[.?!]")){
			String s=p.trim().replaceAll("\\s+"," ").toLowerCase();
			if(!s.matches(".*[a-z0-9].*"))
				continue;
			o.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1)).append("\n");
		}
		System.out.print(o);
	}
}

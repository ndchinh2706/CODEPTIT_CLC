import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("DATA.in"));
		StringBuilder o=new StringBuilder();
		String s;
		while((s=br.readLine())!=null){
			s=s.trim();
			if(s.equals("END"))
				break;
			if(s.isEmpty())
				continue;
			StringBuilder b=new StringBuilder();
			for(String w:s.toLowerCase().split("\\s+"))
				b.append(b.length()>0?" ":"").append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
			o.append(b).append("\n");
		}
		System.out.print(o);
	}
}

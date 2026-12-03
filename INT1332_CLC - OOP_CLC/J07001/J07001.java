import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("DATA.in"));
		StringBuilder o=new StringBuilder();
		String s;
		while((s=br.readLine())!=null)
			o.append(s).append("\n");
		System.out.print(o);
	}
}

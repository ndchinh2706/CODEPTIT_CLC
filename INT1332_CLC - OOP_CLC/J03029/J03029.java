import java.util.*;
import java.io.*;
public class Main{
	static StringBuilder o=new StringBuilder();
	static void w(String s,char p){
		s=s.trim().replaceAll("\\s+"," ").toLowerCase();
		if(s.isEmpty())
			return;
		o.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1)).append(p).append("\n");
	}
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String ln;
		while((ln=br.readLine())!=null){
			StringBuilder c=new StringBuilder();
			for(int i=0;i<ln.length();i++){
				char x=ln.charAt(i);
				if(x=='.'||x=='!'||x=='?'){
					w(c.toString(),x);
					c.setLength(0);
				}
				else
					c.append(x);
			}
			w(c.toString(),'.');
		}
		System.out.print(o);
	}
}

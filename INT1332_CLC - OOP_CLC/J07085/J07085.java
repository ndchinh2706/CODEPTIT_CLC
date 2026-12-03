import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		ObjectInputStream in=new ObjectInputStream(new FileInputStream("DATA.in"));
		ArrayList<String> l=(ArrayList<String>)in.readObject();
		StringBuilder o=new StringBuilder();
		for(String s:l){
			StringBuilder d=new StringBuilder();
			int t=0;
			for(char c:s.toCharArray())
				if(Character.isDigit(c)){
					if(d.length()==0&&c=='0')
						continue;
					d.append(c);
					t+=c-'0';
				}
			o.append(d.length()==0?"0":d.toString()).append(" ").append(t).append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("DATA.in"));
		ArrayList<String> a=new ArrayList<String>();
		while(sc.hasNext()){
			String s=sc.next();
			try{
				Integer.parseInt(s);
			}
			catch(NumberFormatException e){
				a.add(s);
			}
		}
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(String s:a)
			o.append(o.length()>0?" ":"").append(s);
		System.out.println(o);
	}
}

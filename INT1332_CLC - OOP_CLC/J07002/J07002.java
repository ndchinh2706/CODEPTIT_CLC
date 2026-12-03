import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("DATA.in"));
		long t=0;
		while(sc.hasNext()){
			String s=sc.next();
			try{
				t+=Integer.parseInt(s);
			}
			catch(NumberFormatException e){
			}
		}
		System.out.println(t);
	}
}

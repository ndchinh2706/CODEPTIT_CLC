import java.util.*;
import java.io.*;
import java.math.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("DATA.in"));
		String s=sc.next();
		StringBuilder o=new StringBuilder();
		while(s.length()>1){
			int k=s.length()/2;
			s=new BigInteger(s.substring(0,k)).add(new BigInteger(s.substring(k))).toString();
			o.append(s).append("\n");
		}
		System.out.print(o);
	}
}

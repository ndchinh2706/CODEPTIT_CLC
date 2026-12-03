import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			int k=Integer.parseInt(br.readLine().trim());
			boolean[] c=new boolean[26];
			int d=0;
			for(int i=0;i<s.length();i++)
				if(!c[s.charAt(i)-'a']){
					c[s.charAt(i)-'a']=true;
					d++;
				}
			o.append(s.length()>=26&&26-d<=k?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

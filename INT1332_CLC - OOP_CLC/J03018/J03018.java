import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			if(s.isEmpty()){
				t++;
				continue;
			}
			int n=s.length();
			int r=Integer.parseInt(s.substring(Math.max(0,n-2)))%4;
			o.append(r==0?4:0).append("\n");
		}
		System.out.print(o);
	}
}

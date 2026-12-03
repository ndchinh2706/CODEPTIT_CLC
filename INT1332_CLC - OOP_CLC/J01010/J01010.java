import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			StringBuilder r=new StringBuilder();
			boolean ok=true;
			for(int i=0;i<s.length();i++){
				char c=s.charAt(i);
				if(c=='0'||c=='8'||c=='9')
					r.append('0');
				else if(c=='1')
					r.append('1');
				else{
					ok=false;
					break;
				}
			}
			if(ok){
				int i=0;
				while(i<r.length()&&r.charAt(i)=='0')
					i++;
				if(i==r.length())
					ok=false;
				else
					o.append(r.substring(i)).append("\n");
			}
			if(!ok)
				o.append("INVALID\n");
		}
		System.out.print(o);
	}
}

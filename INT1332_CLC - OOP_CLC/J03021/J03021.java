import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] a) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		String k="22233344455566677778889999";
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().toUpperCase();
			if(s.trim().isEmpty()){
				t++;
				continue;
			}
			StringBuilder d=new StringBuilder();
			for(int i=0;i<s.length();i++){
				char c=s.charAt(i);
				if(c>='A'&&c<='Z')
					d.append(k.charAt(c-'A'));
			}
			String x=d.toString();
			o.append(d.reverse().toString().equals(x)?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			char[] k=new char[s.length()];
			int p=0;
			boolean ok=true;
			for(int i=0;i<s.length()&&ok;i++){
				char c=s.charAt(i);
				if(c=='('||c=='['||c=='{')
					k[p++]=c;
				else{
					char m=c==')'?'(':c==']'?'[':'{';
					if(p==0||k[p-1]!=m)
						ok=false;
					else
						p--;
				}
			}
			o.append(ok&&p==0?"YES":"NO").append("\n");
		}
		System.out.print(o);
	}
}

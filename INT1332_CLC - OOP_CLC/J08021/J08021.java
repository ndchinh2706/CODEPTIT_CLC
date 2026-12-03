import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine().trim();
			int[] k=new int[s.length()+1];
			int p=0,r=0;
			k[p++]=-1;
			for(int i=0;i<s.length();i++){
				if(s.charAt(i)=='(')
					k[p++]=i;
				else{
					p--;
					if(p==0)
						k[p++]=i;
					else
						r=Math.max(r,i-k[p-1]);
				}
			}
			o.append(r).append("\n");
		}
		System.out.print(o);
	}
}

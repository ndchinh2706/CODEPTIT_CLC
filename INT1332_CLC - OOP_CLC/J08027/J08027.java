import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String s=br.readLine();
		if(s==null)
			s="";
		int n=s.length();
		char[] l=new char[n],r=new char[n];
		int a=0,b=0;
		for(int i=0;i<n;i++){
			char c=s.charAt(i);
			if(c=='-'){
				if(a>0)
					a--;
			}
			else if(c=='<'){
				if(a>0)
					r[b++]=l[--a];
			}
			else if(c=='>'){
				if(b>0)
					l[a++]=r[--b];
			}
			else
				l[a++]=c;
		}
		StringBuilder o=new StringBuilder();
		o.append(l,0,a);
		for(int i=b-1;i>=0;i--)
			o.append(r[i]);
		System.out.println(o);
	}
}

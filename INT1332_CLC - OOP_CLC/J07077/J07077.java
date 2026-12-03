import java.util.*;
import java.io.*;
public class Main{
	static int uu(char c){
		return c=='+'||c=='-'?1:c=='*'||c=='/'?2:0;
	}
	static void tinh(Stack<Long> v,Stack<Character> p){
		long b=v.pop(),a=v.pop();
		char c=p.pop();
		v.push(c=='+'?a+b:c=='-'?a-b:c=='*'?a*b:a/b);
	}
	static long eval(String s){
		Stack<Long> v=new Stack<Long>();
		Stack<Character> p=new Stack<Character>();
		for(int i=0;i<s.length();i++){
			char c=s.charAt(i);
			if(c==' ')
				continue;
			if(Character.isDigit(c)){
				long x=0;
				while(i<s.length()&&Character.isDigit(s.charAt(i)))
					x=x*10+s.charAt(i++)-'0';
				i--;
				v.push(x);
			}
			else if(c=='(')
				p.push(c);
			else if(c==')'){
				while(p.peek()!='(')
					tinh(v,p);
				p.pop();
			}
			else{
				while(!p.isEmpty()&&uu(p.peek())>=uu(c))
					tinh(v,p);
				p.push(c);
			}
		}
		while(!p.isEmpty())
			tinh(v,p);
		return v.pop();
	}
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("BIEUTHUC.in"));
		int t=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(t-->0){
			String s=br.readLine();
			if(s.trim().isEmpty()){
				t++;
				continue;
			}
			o.append(eval(s.trim())).append("\n");
		}
		System.out.print(o);
	}
}

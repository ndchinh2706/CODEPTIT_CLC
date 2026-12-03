import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		StringBuilder b=new StringBuilder();
		for(int i=0;i<s.length();i++){
			int k=b.length();
			if(k>0&&b.charAt(k-1)==s.charAt(i))
				b.deleteCharAt(k-1);
			else
				b.append(s.charAt(i));
		}
		System.out.println(b.length()==0?"Empty String":b.toString());
	}
}

import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int[] l=new int[26],r=new int[26];
		Arrays.fill(l,-1);
		for(int i=0;i<s.length();i++){
			int c=s.charAt(i)-'A';
			if(l[c]<0)
				l[c]=i;
			else
				r[c]=i;
		}
		int d=0;
		for(int i=0;i<26;i++)
			for(int j=0;j<26;j++)
				if(l[i]<l[j]&&l[j]<r[i]&&r[i]<r[j])
					d++;
		System.out.println(d);
	}
}

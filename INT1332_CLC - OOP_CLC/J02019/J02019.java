import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt(),b=sc.nextInt();
		long[] s=new long[b+1];
		for(int i=1;i<=b/2;i++)
			for(int j=2*i;j<=b;j+=i)
				s[j]+=i;
		int c=0;
		for(int i=a;i<=b;i++)
			if(s[i]>i)
				c++;
		System.out.println(c);
	}
}

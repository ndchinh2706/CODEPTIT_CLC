import java.util.*;
public class Main{
	static int n,k,c;
	static int[] x=new int[12];
	static StringBuilder o=new StringBuilder();
	static void f(int i){
		for(int v=x[i-1]+1;v<=n-k+i;v++){
			x[i]=v;
			if(i==k){
				c++;
				for(int j=1;j<=k;j++)
					o.append(x[j]);
				o.append(" ");
			}
			else
				f(i+1);
		}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		k=sc.nextInt();
		f(1);
		o.append("\nTong cong co ").append(c).append(" to hop\n");
		System.out.print(o);
	}
}

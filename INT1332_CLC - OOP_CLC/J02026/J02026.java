import java.util.*;
public class Main{
	static int n,k;
	static int[] v,x=new int[16];
	static StringBuilder o=new StringBuilder();
	static void f(int i,int s){
		for(int j=s;j<=n-k+i;j++){
			x[i]=v[j];
			if(i==k-1){
				for(int t=0;t<k;t++)
					o.append(x[t]).append(t<k-1?" ":"\n");
			}
			else
				f(i+1,j+1);
		}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
			n=sc.nextInt();
			k=sc.nextInt();
			v=new int[n];
			for(int i=0;i<n;i++)
				v[i]=sc.nextInt();
			Arrays.sort(v);
			f(0,0);
		}
		System.out.print(o);
	}
}

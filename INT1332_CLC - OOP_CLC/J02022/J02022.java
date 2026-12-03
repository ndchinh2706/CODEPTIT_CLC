import java.util.*;
public class Main{
	static int n;
	static int[] x=new int[12];
	static boolean[] u=new boolean[12];
	static StringBuilder o=new StringBuilder();
	static void f(int i){
		for(int v=1;v<=n;v++)
			if(!u[v]&&(i==0||Math.abs(v-x[i-1])!=1)){
				x[i]=v;
				u[v]=true;
				if(i==n-1){
					for(int j=0;j<n;j++)
						o.append(x[j]);
					o.append("\n");
				}
				else
					f(i+1);
				u[v]=false;
			}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
			n=sc.nextInt();
			f(0);
			o.append("\n");
		}
		System.out.print(o);
	}
}

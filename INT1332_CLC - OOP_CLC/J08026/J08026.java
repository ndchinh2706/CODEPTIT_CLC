import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		int q=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(q-->0){
			int s=sc.nextInt(),t=sc.nextInt(),M=20005;
			int[] d=new int[M];
			Arrays.fill(d,-1);
			ArrayDeque<Integer> k=new ArrayDeque<Integer>();
			d[s]=0;
			k.add(s);
			while(!k.isEmpty()&&d[t]<0){
				int u=k.poll();
				int[] v={u-1,u*2};
				for(int x:v)
					if(x>0&&x<M&&d[x]<0){
						d[x]=d[u]+1;
						k.add(x);
					}
			}
			o.append(d[t]).append("\n");
		}
		System.out.print(o);
	}
}

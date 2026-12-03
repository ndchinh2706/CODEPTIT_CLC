import java.util.*;
public class Main{
	static boolean p(int s){
		if(s<2)
			return false;
		for(int i=2;i*i<=s;i++)
			if(s%i==0)
				return false;
		return true;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=sc.nextInt();
			Integer[] v=new Integer[n];
			for(int i=0;i<n;i++)
				v[i]=sc.nextInt();
			Arrays.sort(v,Collections.reverseOrder());
			ArrayList<int[]> r=new ArrayList<int[]>();
			for(int m=1;m<(1<<n);m++){
				int s=0,k=0;
				int[] x=new int[Integer.bitCount(m)];
				for(int i=0;i<n;i++)
					if((m>>i&1)==1){
						s+=v[i];
						x[k++]=v[i];
					}
				if(p(s))
					r.add(x);
			}
			Collections.sort(r,new Comparator<int[]>(){
				public int compare(int[] p,int[] q){
					for(int i=0;i<p.length&&i<q.length;i++)
						if(p[i]!=q[i])
							return p[i]-q[i];
					return p.length-q.length;
				}
			});
			for(int[] x:r){
				for(int i=0;i<x.length;i++)
					o.append(x[i]).append(i<x.length-1?" ":"\n");
			}
		}
		System.out.print(o);
	}
}

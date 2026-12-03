import java.util.*;
import java.io.*;
public class Main{
	static String quay(String s,int[] p){
		char[] c=s.toCharArray();
		c[p[1]]=s.charAt(p[0]);
		c[p[2]]=s.charAt(p[1]);
		c[p[3]]=s.charAt(p[2]);
		c[p[0]]=s.charAt(p[3]);
		return new String(c);
	}
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		int[][] r={{0,1,4,3},{1,2,5,4}};
		StringBuilder o=new StringBuilder();
		while(t-->0){
			StringBuilder a=new StringBuilder(),b=new StringBuilder();
			for(int i=0;i<6;i++)
				a.append(sc.nextInt());
			for(int i=0;i<6;i++)
				b.append(sc.nextInt());
			String s=a.toString(),e=b.toString();
			HashMap<String,Integer> d=new HashMap<String,Integer>();
			ArrayDeque<String> q=new ArrayDeque<String>();
			d.put(s,0);
			q.add(s);
			while(!q.isEmpty()&&!d.containsKey(e)){
				String u=q.poll();
				for(int[] p:r){
					String v=quay(u,p);
					if(!d.containsKey(v)){
						d.put(v,d.get(u)+1);
						q.add(v);
					}
				}
			}
			o.append(d.containsKey(e)?d.get(e).intValue():-1).append("\n");
		}
		System.out.print(o);
	}
}

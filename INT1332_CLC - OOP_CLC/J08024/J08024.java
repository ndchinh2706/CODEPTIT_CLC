import java.util.*;
import java.io.*;
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			int n=sc.nextInt();
			ArrayDeque<Long> q=new ArrayDeque<Long>();
			q.add(9L);
			while(true){
				long x=q.poll();
				if(x%n==0){
					o.append(x).append("\n");
					break;
				}
				q.add(x*10);
				q.add(x*10+9);
			}
		}
		System.out.print(o);
	}
}

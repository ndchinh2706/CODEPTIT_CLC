import java.util.*;
import java.io.*;
public class Main{
	static class Pair<K,V>{
		private K a;
		private V b;
		public Pair(K a,V b){
			this.a=a;
			this.b=b;
		}
		static boolean nt(Object o){
			int n=((Number)o).intValue();
			if(n<2)
				return false;
			for(int i=2;(long)i*i<=n;i++)
				if(n%i==0)
					return false;
			return true;
		}
		public boolean isPrime(){
			return nt(a)&&nt(b);
		}
		public String toString(){
			return a+" "+b;
		}
	}
	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(new File("DATA.in"));
		int t = sc.nextInt();
		while(t-->0){
			int n = sc.nextInt();
			boolean check = false;
			for(int i = 2; i <= 2*Math.sqrt(n); i++){
				Pair<Integer, Integer> p = new Pair<>(i, n-i);
				if(p.isPrime()){
					System.out.println(p);
					check = true;
					break;
				}
			}
			if(!check) System.out.println(-1);
		}
	}
}

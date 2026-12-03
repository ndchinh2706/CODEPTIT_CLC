import java.util.*;
public class Main{
	static class Pair<K,V>{
		private K first;
		private V second;
		public Pair(K first,V second){
			this.first=first;
			this.second=second;
		}
		private static boolean p(int n){
			if(n<2)
				return false;
			for(int i=2;(long)i*i<=n;i++)
				if(n%i==0)
					return false;
			return true;
		}
		public boolean isPrime(){
			return p((Integer)first)&&p((Integer)second);
		}
		public String toString(){
			return first+" "+second;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
			int n = sc.nextInt();
			boolean check = false;
			for(int i = 2; i <= n/2; i++){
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

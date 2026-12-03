import java.util.*;
class SoPhuc{
	private long a,b;
	public SoPhuc(long a,long b){
		this.a=a;
		this.b=b;
	}
	public SoPhuc cong(SoPhuc q){
		return new SoPhuc(a+q.a,b+q.b);
	}
	public SoPhuc nhan(SoPhuc q){
		return new SoPhuc(a*q.a-b*q.b,a*q.b+b*q.a);
	}
	public String toString(){
		return a+(b<0?" - ":" + ")+Math.abs(b)+"i";
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			SoPhuc a=new SoPhuc(sc.nextLong(),sc.nextLong()),b=new SoPhuc(sc.nextLong(),sc.nextLong());
			SoPhuc s=a.cong(b);
			o.append(s.nhan(a)).append(", ").append(s.nhan(s)).append("\n");
		}
		System.out.print(o);
	}
}

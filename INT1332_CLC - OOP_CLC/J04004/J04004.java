import java.util.*;
class PhanSo{
	private long tu,mau;
	public PhanSo(long tu,long mau){
		this.tu=tu;
		this.mau=mau;
		long d=g(tu,mau);
		this.tu/=d;
		this.mau/=d;
	}
	private static long g(long a,long b){
		return b==0?a:g(b,a%b);
	}
	public PhanSo cong(PhanSo q){
		return new PhanSo(tu*q.mau+q.tu*mau,mau*q.mau);
	}
	public String toString(){
		return tu+"/"+mau;
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		PhanSo p=new PhanSo(sc.nextLong(),sc.nextLong()),q=new PhanSo(sc.nextLong(),sc.nextLong());
		System.out.println(p.cong(q));
	}
}

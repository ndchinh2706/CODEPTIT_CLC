import java.util.*;
class PhanSo{
	private long tu,mau;
	public PhanSo(long tu,long mau){
		this.tu=tu;
		this.mau=mau;
	}
	private static long g(long a,long b){
		return b==0?a:g(b,a%b);
	}
	public void rutGon(){
		long d=g(tu,mau);
		tu/=d;
		mau/=d;
	}
	public String toString(){
		return tu+"/"+mau;
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		PhanSo p=new PhanSo(sc.nextLong(),sc.nextLong());
		p.rutGon();
		System.out.println(p);
	}
}

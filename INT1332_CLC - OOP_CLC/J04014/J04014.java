import java.util.*;
import java.math.BigInteger;
class PhanSo{
	private BigInteger tu,mau;
	public PhanSo(BigInteger tu,BigInteger mau){
		if(mau.signum()<0){
			tu=tu.negate();
			mau=mau.negate();
		}
		BigInteger g=tu.gcd(mau);
		this.tu=tu.divide(g);
		this.mau=mau.divide(g);
	}
	public PhanSo(long tu,long mau){
		this(BigInteger.valueOf(tu),BigInteger.valueOf(mau));
	}
	public PhanSo cong(PhanSo q){
		return new PhanSo(tu.multiply(q.mau).add(q.tu.multiply(mau)),mau.multiply(q.mau));
	}
	public PhanSo nhan(PhanSo q){
		return new PhanSo(tu.multiply(q.tu),mau.multiply(q.mau));
	}
	public String toString(){
		return tu+"/"+mau;
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			PhanSo a=new PhanSo(sc.nextLong(),sc.nextLong()),b=new PhanSo(sc.nextLong(),sc.nextLong());
			PhanSo s=a.cong(b),c=s.nhan(s),d=a.nhan(b).nhan(c);
			o.append(c).append(" ").append(d).append("\n");
		}
		System.out.print(o);
	}
}

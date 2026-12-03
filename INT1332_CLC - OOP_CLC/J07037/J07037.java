import java.util.*;
import java.io.*;
class DoanhNghiep{
	private String ma,ten,sl;
	public DoanhNghiep(String ma,String ten,String sl){
		this.ma=ma;
		this.ten=ten;
		this.sl=sl;
	}
	public boolean lon(DoanhNghiep o){
		return ma.compareTo(o.ma)>0;
	}
	public String toString(){
		return ma+" "+ten+" "+sl;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(new File("DN.in"));
		int n=sc.nextInt();
		sc.nextLine();
		DoanhNghiep[] a=new DoanhNghiep[n];
		for(int i=0;i<n;i++)
			a[i]=new DoanhNghiep(sc.nextLine(),sc.nextLine(),sc.nextLine());
		for(int i=0;i<n-1;i++)
			for(int j=i+1;j<n;j++)
				if(a[i].lon(a[j])){
					DoanhNghiep t=a[i];
					a[i]=a[j];
					a[j]=t;
				}
		StringBuilder o=new StringBuilder();
		for(DoanhNghiep x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class MatHang{
	private String ma;
	private long n,x,dg,t,th;
	public MatHang(String ma,long n){
		this.ma=ma;
		this.n=n;
		char a=ma.charAt(0),b=ma.charAt(ma.length()-1);
		x=(n*(a=='A'?60:70)+50)/100;
		dg=b=='Y'?110000:135000;
		t=x*dg;
		th=t*(a=='A'?(b=='Y'?8:11):(b=='Y'?17:22))/100;
	}
	public String toString(){
		return ma+" "+n+" "+x+" "+dg+" "+t+" "+th;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++)
			o.append(new MatHang(br.readLine().trim(),Long.parseLong(br.readLine().trim()))).append("\n");
		System.out.print(o);
	}
}

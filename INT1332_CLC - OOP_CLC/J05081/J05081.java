import java.util.*;
import java.io.*;
class MatHang implements Comparable<MatHang>{
	private String ma,ten,dv;
	private long mua,ban;
	public MatHang(int i,String ten,String dv,long mua,long ban){
		ma=String.format("MH%03d",i);
		this.ten=ten;
		this.dv=dv;
		this.mua=mua;
		this.ban=ban;
	}
	public int compareTo(MatHang o){
		long a=ban-mua,b=o.ban-o.mua;
		return a!=b?Long.compare(b,a):ma.compareTo(o.ma);
	}
	public String toString(){
		return ma+" "+ten+" "+dv+" "+mua+" "+ban+" "+(ban-mua);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<MatHang> a=new ArrayList<MatHang>();
		for(int i=1;i<=n;i++)
			a.add(new MatHang(i,br.readLine().trim(),br.readLine().trim(),Long.parseLong(br.readLine().trim()),Long.parseLong(br.readLine().trim())));
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(MatHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

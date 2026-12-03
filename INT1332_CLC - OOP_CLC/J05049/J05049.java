import java.util.*;
import java.io.*;
class MatHang implements Comparable<MatHang>{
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
	public String getMa(){
		return ma;
	}
	public int compareTo(MatHang o){
		return Long.compare(o.th,th);
	}
	public String toString(){
		return ma+" "+n+" "+x+" "+dg+" "+t+" "+th;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<MatHang> a=new ArrayList<MatHang>();
		for(int i=0;i<n;i++)
			a.add(new MatHang(br.readLine().trim(),Long.parseLong(br.readLine().trim())));
		String g=br.readLine().trim();
		Collections.sort(a);
		StringBuilder o=new StringBuilder();
		for(MatHang x:a)
			if(x.getMa().startsWith(g))
				o.append(x).append("\n");
		System.out.print(o);
	}
}

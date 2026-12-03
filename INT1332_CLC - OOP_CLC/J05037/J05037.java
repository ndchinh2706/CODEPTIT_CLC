import java.util.*;
import java.io.*;
class MatHang{
	private String ma,ten,dv;
	private long vc,tt,gb;
	public MatHang(int i,String ten,String dv,long g,long sl){
		ma=String.format("MH%02d",i);
		this.ten=ten;
		this.dv=dv;
		vc=Math.round(g*sl*0.05);
		tt=g*sl+vc;
		long d=sl*10000;
		gb=(tt*102+d-1)/d*100;
	}
	public long getGb(){
		return gb;
	}
	public String toString(){
		return ma+" "+ten+" "+dv+" "+vc+" "+tt+" "+gb;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<MatHang> a=new ArrayList<MatHang>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),d=br.readLine().trim();
			long g=Long.parseLong(br.readLine().trim()),s=Long.parseLong(br.readLine().trim());
			a.add(new MatHang(i,t,d,g,s));
		}
		Collections.sort(a,new Comparator<MatHang>(){
			public int compare(MatHang x,MatHang y){
				return Long.compare(y.getGb(),x.getGb());
			}
		});
		StringBuilder o=new StringBuilder();
		for(MatHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class MatHang{
	private int ma;
	private String ten,nhom;
	private double mua,ban;
	public MatHang(int ma,String ten,String nhom,double mua,double ban){
		this.ma=ma;
		this.ten=ten;
		this.nhom=nhom;
		this.mua=mua;
		this.ban=ban;
	}
	public double getLoiNhuan(){
		return ban-mua;
	}
	public String toString(){
		return ma+" "+ten+" "+nhom+" "+String.format(Locale.US,"%.2f",getLoiNhuan());
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<MatHang> a=new ArrayList<MatHang>();
		for(int i=1;i<=n;i++){
			String t=br.readLine().trim(),g=br.readLine().trim();
			double x=Double.parseDouble(br.readLine().trim()),y=Double.parseDouble(br.readLine().trim());
			a.add(new MatHang(i,t,g,x,y));
		}
		Collections.sort(a,new Comparator<MatHang>(){
			public int compare(MatHang x,MatHang y){
				return Double.compare(y.getLoiNhuan(),x.getLoiNhuan());
			}
		});
		StringBuilder o=new StringBuilder();
		for(MatHang x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

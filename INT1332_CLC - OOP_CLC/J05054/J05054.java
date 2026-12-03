import java.util.*;
import java.io.*;
class HocSinh{
	private String ma,ten;
	private int d;
	public int hang;
	public HocSinh(int i,String ten,String s){
		ma=String.format("HS%02d",i);
		this.ten=ten;
		d=(int)Math.round(Double.parseDouble(s)*10);
	}
	public int getD(){
		return d;
	}
	public String toString(){
		String x=d<50?"Yeu":d<70?"Trung Binh":d<90?"Kha":"Gioi";
		return ma+" "+ten+" "+(d/10)+"."+(d%10)+" "+x+" "+hang;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<HocSinh> a=new ArrayList<HocSinh>();
		for(int i=1;i<=n;i++)
			a.add(new HocSinh(i,br.readLine().trim(),br.readLine().trim()));
		StringBuilder o=new StringBuilder();
		for(HocSinh x:a){
			x.hang=1;
			for(HocSinh y:a)
				if(y.getD()>x.getD())
					x.hang++;
			o.append(x).append("\n");
		}
		System.out.print(o);
	}
}

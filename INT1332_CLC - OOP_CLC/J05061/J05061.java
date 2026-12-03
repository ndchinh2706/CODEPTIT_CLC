import java.util.*;
import java.io.*;
class ThiSinh{
	private String ma,ten;
	private int tuoi,d;
	public ThiSinh(int i,String ten,String ns,String a,String b){
		ma=String.format("PH%02d",i);
		this.ten=ten;
		tuoi=2021-Integer.parseInt(ns.substring(6));
		int x=(int)Math.round(Double.parseDouble(a)*10),y=(int)Math.round(Double.parseDouble(b)*10);
		int s=x+y+(Math.min(x,y)>=80?20:Math.min(x,y)>=75?10:0);
		d=Math.min(10,(s+10)/20);
	}
	public int getD(){
		return d;
	}
	public String toString(){
		String x=d<5?"Truot":d<7?"Trung binh":d==7?"Kha":d==8?"Gioi":"Xuat sac";
		return ma+" "+ten+" "+tuoi+" "+d+" "+x;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<ThiSinh> a=new ArrayList<ThiSinh>();
		for(int i=1;i<=n;i++)
			a.add(new ThiSinh(i,br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		Collections.sort(a,new Comparator<ThiSinh>(){
			public int compare(ThiSinh x,ThiSinh y){
				return y.getD()-x.getD();
			}
		});
		StringBuilder o=new StringBuilder();
		for(ThiSinh x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

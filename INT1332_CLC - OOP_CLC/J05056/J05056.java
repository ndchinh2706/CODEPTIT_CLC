import java.util.*;
import java.io.*;
class VanDongVien{
	private String ma,ten;
	private int tt,ut;
	public int hang;
	public VanDongVien(int i,String ten,String ns,String a,String b){
		ma=String.format("VDV%02d",i);
		this.ten=ten;
		int t=2021-Integer.parseInt(ns.substring(6));
		ut=t<18?0:t<25?1:t<32?2:3;
		tt=giay(b)-giay(a);
	}
	static int giay(String s){
		String[] x=s.split(":");
		return Integer.parseInt(x[0])*3600+Integer.parseInt(x[1])*60+Integer.parseInt(x[2]);
	}
	static String in(int s){
		return String.format("%02d:%02d:%02d",s/3600,s%3600/60,s%60);
	}
	public int getXh(){
		return tt-ut;
	}
	public String toString(){
		return ma+" "+ten+" "+in(tt)+" "+in(ut)+" "+in(tt-ut)+" "+hang;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<VanDongVien> a=new ArrayList<VanDongVien>();
		for(int i=1;i<=n;i++)
			a.add(new VanDongVien(i,br.readLine().trim(),br.readLine().trim(),br.readLine().trim(),br.readLine().trim()));
		for(VanDongVien x:a){
			x.hang=1;
			for(VanDongVien y:a)
				if(y.getXh()<x.getXh())
					x.hang++;
		}
		Collections.sort(a,new Comparator<VanDongVien>(){
			public int compare(VanDongVien x,VanDongVien y){
				return x.hang-y.hang;
			}
		});
		StringBuilder o=new StringBuilder();
		for(VanDongVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

import java.util.*;
import java.io.*;
class NhanVien implements Comparable<NhanVien>{
	private String cv,bac,sh,ten;
	public NhanVien(String cv,String ma,String ten){
		this.cv=cv;
		bac=ma.substring(2,4);
		sh=ma.substring(4);
		this.ten=ten;
	}
	public boolean co(String k){
		return ten.toLowerCase().contains(k.toLowerCase());
	}
	public int compareTo(NhanVien o){
		int c=o.bac.compareTo(bac);
		return c!=0?c:sh.compareTo(o.sh);
	}
	public String toString(){
		return ten+" "+cv+" "+sh+" "+bac;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		Scanner sc=new Scanner(System.in,"UTF-8");
		int n=sc.nextInt(),gd=0,tp=0,pp=0;
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		for(int i=0;i<n;i++){
			String m=sc.next(),c=m.substring(0,2);
			String t=sc.nextLine().trim();
			int h=Integer.parseInt(m.substring(4));
			if(c.equals("GD")&&(h>1||gd++>=1)||c.equals("TP")&&(h>3||tp++>=3)||c.equals("PP")&&(h>3||pp++>=3))
				c="NV";
			a.add(new NhanVien(c,m,t));
		}
		Collections.sort(a);
		int q=Integer.parseInt(sc.next().trim());
		sc.nextLine();
		StringBuilder o=new StringBuilder();
		while(q-->0&&sc.hasNextLine()){
			String c=sc.nextLine().trim();
			for(NhanVien x:a)
				if(x.co(c))
					o.append(x).append("\n");
			o.append("\n");
		}
		PrintStream w=new PrintStream(new FileOutputStream(FileDescriptor.out),true,"UTF-8");
		w.print(o);
		w.flush();
	}
}

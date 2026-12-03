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
	public String getCv(){
		return cv;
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
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim()),gd=0,tp=0,pp=0;
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		for(int i=0;i<n;i++){
			String s=br.readLine().trim();
			int k=s.indexOf(' ');
			String m=s.substring(0,k),c=m.substring(0,2);
			if(c.equals("GD")&&++gd>1||c.equals("TP")&&++tp>3||c.equals("PP")&&++pp>3)
				c="NV";
			a.add(new NhanVien(c,m,s.substring(k+1).trim()));
		}
		Collections.sort(a);
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String c=br.readLine().trim();
			for(NhanVien x:a)
				if(x.getCv().equals(c))
					o.append(x).append("\n");
			o.append("\n");
		}
		System.out.print(o);
	}
}

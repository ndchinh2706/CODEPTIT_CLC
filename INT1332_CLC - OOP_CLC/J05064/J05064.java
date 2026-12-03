import java.util.*;
import java.io.*;
class GiaoVien{
	private String ma,ten;
	private long bac,pc,tn;
	public GiaoVien(String ma,String ten,long l){
		this.ma=ma;
		this.ten=ten;
		bac=Long.parseLong(ma.substring(2));
		String c=ma.substring(0,2);
		pc=c.equals("HT")?2000000:c.equals("HP")?900000:500000;
		tn=l*bac+pc;
	}
	public String toString(){
		return ma+" "+ten+" "+bac+" "+pc+" "+tn;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim()),ht=0,hp=0;
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim(),t=br.readLine().trim();
			long l=Long.parseLong(br.readLine().trim());
			if(m.startsWith("HT")&&++ht>1)
				continue;
			if(m.startsWith("HP")&&++hp>2)
				continue;
			o.append(new GiaoVien(m,t,l)).append("\n");
		}
		System.out.print(o);
	}
}

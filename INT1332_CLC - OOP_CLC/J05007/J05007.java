import java.util.*;
import java.io.*;
class NhanVien{
	private String ma,ten,gt,ns,dc,mst,nk;
	public NhanVien(int i,String ten,String gt,String ns,String dc,String mst,String nk){
		ma=String.format("%05d",i);
		this.ten=ten;
		this.gt=gt;
		this.ns=ns;
		this.dc=dc;
		this.mst=mst;
		this.nk=nk;
	}
	public String getKey(){
		return ns.substring(6)+ns.substring(3,5)+ns.substring(0,2);
	}
	public String toString(){
		return ma+" "+ten+" "+gt+" "+ns+" "+dc+" "+mst+" "+nk;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		for(int k=1;k<=n;k++){
			String[] s=new String[6];
			for(int i=0;i<6;i++)
				s[i]=br.readLine().trim();
			a.add(new NhanVien(k,s[0],s[1],s[2],s[3],s[4],s[5]));
		}
		Collections.sort(a,new Comparator<NhanVien>(){
			public int compare(NhanVien x,NhanVien y){
				return x.getKey().compareTo(y.getKey());
			}
		});
		StringBuilder o=new StringBuilder();
		for(NhanVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

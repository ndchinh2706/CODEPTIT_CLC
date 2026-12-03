import java.util.*;
import java.io.*;
class NhanVien{
	private String ma,ten,gt,ns,dc,mst,nk;
	public NhanVien(String ten,String gt,String ns,String dc,String mst,String nk){
		ma="00001";
		this.ten=ten;
		this.gt=gt;
		this.ns=ns;
		this.dc=dc;
		this.mst=mst;
		this.nk=nk;
	}
	public String toString(){
		return ma+" "+ten+" "+gt+" "+ns+" "+dc+" "+mst+" "+nk;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String[] s=new String[6];
		for(int i=0;i<6;i++)
			s[i]=br.readLine().trim();
		System.out.println(new NhanVien(s[0],s[1],s[2],s[3],s[4],s[5]));
	}
}

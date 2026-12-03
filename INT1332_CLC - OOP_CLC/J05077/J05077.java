import java.util.*;
import java.io.*;
class NhanVien{
	private static final int[][] HS={{10,12,14,20},{10,11,13,16},{9,10,12,14},{8,9,11,13}};
	private String ma,ten,pb;
	private long luong;
	public NhanVien(String ma,String ten,String pb,long lcb,long nc){
		this.ma=ma;
		this.ten=ten;
		this.pb=pb;
		int y=Integer.parseInt(ma.substring(1,3));
		int k=y<=3?0:y<=8?1:y<=15?2:3;
		luong=lcb*nc*HS[ma.charAt(0)-'A'][k]*1000;
	}
	public String toString(){
		return ma+" "+ten+" "+pb+" "+luong;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,String> m=new HashMap<String,String>();
		for(int i=0;i<n;i++){
			String s=br.readLine().trim();
			int k=s.indexOf(' ');
			m.put(s.substring(0,k),s.substring(k+1).trim());
		}
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			String a=br.readLine().trim(),b=br.readLine().trim();
			long l=Long.parseLong(br.readLine().trim()),c=Long.parseLong(br.readLine().trim());
			o.append(new NhanVien(a,b,m.get(a.substring(3)),l,c)).append("\n");
		}
		System.out.print(o);
	}
}

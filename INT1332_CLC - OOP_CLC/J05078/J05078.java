import java.util.*;
import java.io.*;
class NhanVien{
	private static final int[][] HS={{10,12,14,20},{10,11,13,16},{9,10,12,14},{8,9,11,13}};
	private String ma,ten;
	private long luong;
	public NhanVien(String ma,String ten,long lcb,long nc){
		this.ma=ma;
		this.ten=ten;
		int y=Integer.parseInt(ma.substring(1,3));
		int k=y<=3?0:y<=8?1:y<=15?2:3;
		luong=lcb*nc*HS[ma.charAt(0)-'A'][k]*1000;
	}
	public String getPb(){
		return ma.substring(3);
	}
	public String toString(){
		return ma+" "+ten+" "+luong;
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
		ArrayList<NhanVien> a=new ArrayList<NhanVien>();
		while(q-->0){
			String x=br.readLine().trim(),y=br.readLine().trim();
			long l=Long.parseLong(br.readLine().trim()),c=Long.parseLong(br.readLine().trim());
			a.add(new NhanVien(x,y,l,c));
		}
		String p=br.readLine().trim();
		StringBuilder o=new StringBuilder("Bang luong phong "+m.get(p)+":\n");
		for(NhanVien x:a)
			if(x.getPb().equals(p))
				o.append(x).append("\n");
		System.out.print(o);
	}
}

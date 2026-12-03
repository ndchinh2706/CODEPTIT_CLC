import java.util.*;
import java.io.*;
class NhomLop implements Comparable<NhomLop>{
	private String ma,mon,gv,phong;
	private int thu,kip;
	public NhomLop(int i,String mon,int thu,int kip,String gv,String phong){
		ma=String.format("HP%03d",i);
		this.mon=mon;
		this.thu=thu;
		this.kip=kip;
		this.gv=gv;
		this.phong=phong;
	}
	public String getGv(){
		return gv;
	}
	public String hien(String ten){
		return ma+" "+ten+" "+thu+" "+kip+" "+phong;
	}
	public String getMon(){
		return mon;
	}
	public int compareTo(NhomLop o){
		if(thu!=o.thu)
			return thu-o.thu;
		if(kip!=o.kip)
			return kip-o.kip;
		return gv.compareTo(o.gv);
	}
	public String toString(){
		return ma+" "+thu+" "+kip+" "+gv+" "+phong;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new FileReader("MONHOC.in"));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,String> h=new HashMap<String,String>();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim();
			h.put(m,br.readLine().trim());
			br.readLine();
		}
		br=new BufferedReader(new FileReader("LICHGD.in"));
		int k=Integer.parseInt(br.readLine().trim());
		ArrayList<NhomLop> a=new ArrayList<NhomLop>();
		for(int i=1;i<=k;i++){
			String m=br.readLine().trim();
			int t=Integer.parseInt(br.readLine().trim()),p=Integer.parseInt(br.readLine().trim());
			a.add(new NhomLop(i,m,t,p,br.readLine().trim(),br.readLine().trim()));
		}
		String c=br.readLine().trim();
		Collections.sort(a);
		StringBuilder o=new StringBuilder("LICH GIANG DAY GIANG VIEN "+c+":\n");
		for(NhomLop x:a)
			if(x.getGv().equals(c))
				o.append(x.hien(h.get(x.getMon()))).append("\n");
		System.out.print(o);
	}
}

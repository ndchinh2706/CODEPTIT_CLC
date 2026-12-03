import java.util.*;
import java.io.*;
class CLB{
	private String ma,ten;
	private long gia;
	public CLB(String ma,String ten,long gia){
		this.ma=ma;
		this.ten=ten;
		this.gia=gia;
	}
	public String getTen(){
		return ten;
	}
	public long getGia(){
		return gia;
	}
}
class TranDau{
	private String ma;
	private CLB c;
	private long dt;
	public TranDau(String ma,CLB c,long sl){
		this.ma=ma;
		this.c=c;
		dt=sl*c.getGia();
	}
	public long getDt(){
		return dt;
	}
	public String toString(){
		return ma+" "+c.getTen()+" "+dt;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,CLB> m=new HashMap<String,CLB>();
		for(int i=0;i<n;i++){
			String a=br.readLine().trim(),b=br.readLine().trim();
			m.put(a,new CLB(a,b,Long.parseLong(br.readLine().trim())));
		}
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			String s=st.nextToken();
			o.append(new TranDau(s,m.get(s.substring(1,3)),Long.parseLong(st.nextToken()))).append("\n");
		}
		System.out.print(o);
	}
}

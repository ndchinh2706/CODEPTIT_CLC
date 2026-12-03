import java.util.*;
import java.io.*;
class CuocGoi{
	private String so,tinh;
	private long ph,tien;
	public CuocGoi(String so,String a,String b,HashMap<String,String> ten,HashMap<String,Long> gia){
		this.so=so;
		long d=phut(b)-phut(a);
		if(so.charAt(0)=='0'){
			String k=so.substring(1,3);
			tinh=ten.get(k);
			ph=d;
			tien=d*gia.get(k);
		}
		else{
			tinh="Noi mang";
			ph=(d+2)/3;
			tien=ph*800;
		}
	}
	static long phut(String s){
		String[] x=s.split(":");
		return Long.parseLong(x[0])*60+Long.parseLong(x[1]);
	}
	public String toString(){
		return so+" "+tinh+" "+ph+" "+tien;
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		HashMap<String,String> t=new HashMap<String,String>();
		HashMap<String,Long> g=new HashMap<String,Long>();
		for(int i=0;i<n;i++){
			String m=br.readLine().trim();
			t.put(m,br.readLine().trim());
			g.put(m,Long.parseLong(br.readLine().trim()));
		}
		int q=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		while(q-->0){
			StringTokenizer st=new StringTokenizer(br.readLine());
			o.append(new CuocGoi(st.nextToken(),st.nextToken(),st.nextToken(),t,g)).append("\n");
		}
		System.out.print(o);
	}
}

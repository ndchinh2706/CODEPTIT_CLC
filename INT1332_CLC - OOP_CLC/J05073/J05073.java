import java.util.*;
import java.io.*;
import java.math.*;
class DonHang{
	private String ma;
	private BigDecimal gia;
	public DonHang(String ma,long dg,long sl){
		this.ma=ma;
		char c=ma.charAt(0);
		long th=c=='T'?2900:c=='C'?1000:c=='D'?800:200,vc=c=='T'?400:c=='C'?300:c=='D'?250:50;
		if(ma.charAt(ma.length()-1)=='C')
			th=th*95/100;
		BigDecimal t=BigDecimal.valueOf(dg*sl).multiply(BigDecimal.valueOf(10000+th+vc)).multiply(BigDecimal.valueOf(12));
		gia=t.divide(BigDecimal.valueOf(100000L*sl),2,RoundingMode.HALF_UP);
	}
	public String toString(){
		return ma+" "+gia.toPlainString();
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		StringBuilder o=new StringBuilder();
		for(int i=0;i<n;i++){
			StringTokenizer st=new StringTokenizer(br.readLine());
			o.append(new DonHang(st.nextToken(),Long.parseLong(st.nextToken()),Long.parseLong(st.nextToken()))).append("\n");
		}
		System.out.print(o);
	}
}

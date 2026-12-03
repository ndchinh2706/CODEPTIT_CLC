import java.util.*;
import java.io.*;
class SinhVien{
	private String ma,ten,lop,ns;
	private float gpa;
	public SinhVien(){
		ma=ten=lop=ns="";
		gpa=0;
	}
	public void nhap(int i,BufferedReader br) throws IOException{
		ma=String.format("B20DCCN%03d",i);
		StringTokenizer st=new StringTokenizer(br.readLine().toLowerCase());
		StringBuilder b=new StringBuilder();
		while(st.hasMoreTokens()){
			String w=st.nextToken();
			b.append(b.length()>0?" ":"").append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
		}
		ten=b.toString();
		lop=br.readLine().trim();
		String[] d=br.readLine().trim().split("/");
		ns=(d[0].length()<2?"0":"")+d[0]+"/"+(d[1].length()<2?"0":"")+d[1]+"/"+d[2];
		gpa=Float.parseFloat(br.readLine().trim());
	}
	public float getGpa(){
		return gpa;
	}
	public String toString(){
		return ma+" "+ten+" "+lop+" "+ns+" "+String.format(Locale.US,"%.2f",gpa);
	}
}
public class Main{
	public static void main(String[] args) throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine().trim());
		ArrayList<SinhVien> a=new ArrayList<SinhVien>();
		for(int i=1;i<=n;i++){
			SinhVien s=new SinhVien();
			s.nhap(i,br);
			a.add(s);
		}
		Collections.sort(a,new Comparator<SinhVien>(){
			public int compare(SinhVien x,SinhVien y){
				return Float.compare(y.getGpa(),x.getGpa());
			}
		});
		StringBuilder o=new StringBuilder();
		for(SinhVien s:a)
			o.append(s).append("\n");
		System.out.print(o);
	}
}

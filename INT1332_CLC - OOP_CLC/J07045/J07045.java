import java.util.*;
import java.io.*;
public class Main{
	static class LoaiPhong implements Comparable<LoaiPhong>{
		private String kh,ten,gia,phi;
		public LoaiPhong(String s){
			StringTokenizer st=new StringTokenizer(s);
			kh=st.nextToken();
			ten=st.nextToken();
			gia=st.nextToken();
			phi=st.nextToken();
		}
		public int compareTo(LoaiPhong o){
			return ten.compareTo(o.ten);
		}
		public String toString(){
			return kh+" "+ten+" "+gia+" "+phi;
		}
	}
	public static void main(String[] args) throws IOException {
		ArrayList<LoaiPhong> ds = new ArrayList<>();
		Scanner in = new Scanner(new File("PHONG.in"));
		int n = Integer.parseInt(in.nextLine().replace("\uFEFF","").trim());
		while(n-->0&&in.hasNext()){
			String s=in.nextLine();
			while(s.trim().isEmpty())
				s=in.nextLine();
			ds.add(new LoaiPhong(s));
		}
		Collections.sort(ds);
		for(LoaiPhong tmp : ds){
			System.out.println(tmp);
		}
	}
}

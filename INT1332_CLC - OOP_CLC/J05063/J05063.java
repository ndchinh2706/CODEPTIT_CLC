import java.util.*;
public class Main{
	static class DaThuc{
		private TreeMap<Integer,Long> m=new TreeMap<Integer,Long>(Collections.reverseOrder());
		public DaThuc(){
		}
		public DaThuc(String s){
			for(String w:s.split("\\+")){
				w=w.trim();
				if(w.isEmpty())
					continue;
				int i=w.indexOf('x');
				long c=Long.parseLong(w.substring(0,i).replace("*","").trim());
				int e=Integer.parseInt(w.substring(w.indexOf('^')+1).trim());
				them(e,c);
			}
		}
		private void them(int e,long c){
			long v=(m.containsKey(e)?m.get(e):0)+c;
			if(v==0)
				m.remove(e);
			else
				m.put(e,v);
		}
		public DaThuc cong(DaThuc o){
			DaThuc r=new DaThuc();
			for(Map.Entry<Integer,Long> x:m.entrySet())
				r.them(x.getKey(),x.getValue());
			for(Map.Entry<Integer,Long> x:o.m.entrySet())
				r.them(x.getKey(),x.getValue());
			return r;
		}
		public String toString(){
			StringBuilder b=new StringBuilder();
			for(Map.Entry<Integer,Long> x:m.entrySet())
				b.append(b.length()>0?" + ":"").append(x.getValue()).append("*x^").append(x.getKey());
			return b.toString();
		}
	}
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-->0){
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}

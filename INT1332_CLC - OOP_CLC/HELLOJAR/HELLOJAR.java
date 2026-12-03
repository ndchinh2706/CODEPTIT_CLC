import java.util.*;
import java.io.*;
class Subject{
	private String ma,ten;
	private int tc;
	public Subject(String ma,String ten,int tc){
		this.ma=ma;
		this.ten=ten;
		this.tc=tc;
	}
	public String getTen(){
		return ten;
	}
	public int getTc(){
		return tc;
	}
}
class Student{
	private String ma,ten;
	public Student(String ma,String ten){
		this.ma=ma;
		this.ten=ten;
	}
	public String getMa(){
		return ma;
	}
	public String getTen(){
		return ten;
	}
}
class Rule{
	private String so,ten;
	private double gia;
	public Rule(String so,String ten,double gia){
		this.so=so;
		this.ten=ten;
		this.gia=gia;
	}
	public String getSo(){
		return so;
	}
	public double getGia(){
		return gia;
	}
}
class Invoice{
	private Student s;
	private ArrayList<Subject> m;
	private Rule r;
	public Invoice(Student s,ArrayList<Subject> m,Rule r){
		this.s=s;
		this.m=m;
		this.r=r;
	}
	public Student getStudent(){
		return s;
	}
	public ArrayList<Subject> getSubjects(){
		return m;
	}
	public Rule getRule(){
		return r;
	}
	public double getTotal(){
		int t=0;
		for(Subject x:m)
			t+=x.getTc();
		return t*r.getGia();
	}
}
class PaymentController{
	public Invoice getInvoice(){
		try{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in,"UTF-8"));
			ArrayList<String> l=new ArrayList<String>();
			String z;
			while((z=br.readLine())!=null)
				if(!z.trim().isEmpty())
					l.add(z.replace("\uFEFF","").trim());
			int p=0;
			Student s=new Student(l.get(p++),l.get(p++));
			int n=Integer.parseInt(l.get(p++));
			ArrayList<Subject> m=new ArrayList<Subject>();
			for(int i=0;i<n;i++)
				m.add(new Subject(l.get(p++),l.get(p++),Integer.parseInt(l.get(p++))));
			Rule r=new Rule(l.get(p++),l.get(p++),Double.parseDouble(l.get(p++)));
			return new Invoice(s,m,r);
		}
		catch(IOException e){
			return null;
		}
	}
}
class InvoiceView{
	public static void show(Invoice v){
		try{
			PrintStream o=new PrintStream(new FileOutputStream(FileDescriptor.out),true,"UTF-8");
			o.println("M\u00E3 sinh vi\u00EAn: "+v.getStudent().getMa());
			o.println("H\u1ECD t\u00EAn: "+v.getStudent().getTen());
			o.println("C\u00E1c m\u00F4n h\u1ECDc:");
			for(Subject x:v.getSubjects())
				o.println(x.getTen());
			o.println("H\u1ECDc ph\u00ED ph\u1EA3i n\u1ED9p l\u00E0: "+v.getTotal());
			o.println("Theo Q\u0110: "+v.getRule().getSo());
			o.flush();
		}
		catch(UnsupportedEncodingException e){
		}
	}
}
public class Main{
	public static void main(String[] args) {
		PaymentController pc = new PaymentController();
		Invoice invoice = pc.getInvoice();
		InvoiceView.show(invoice);
	}
}

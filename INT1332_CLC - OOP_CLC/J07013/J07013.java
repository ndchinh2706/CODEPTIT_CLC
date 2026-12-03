import java.util.*;
import java.io.*;
import java.text.*;
class SinhVien implements Serializable{
	private String ma,ten,lop;
	private Date ngaysinh;
	private float gpa;
	public String toString(){
		SimpleDateFormat f=new SimpleDateFormat("dd/MM/yyyy");
		f.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
		return ma+" "+ten+" "+lop+" "+f.format(ngaysinh)+" "+String.format(Locale.US,"%.2f",gpa);
	}
}
class Doc extends ObjectInputStream{
	public Doc(InputStream in) throws IOException{
		super(in);
	}
	protected ObjectStreamClass readClassDescriptor() throws IOException,ClassNotFoundException{
		ObjectStreamClass d=super.readClassDescriptor();
		if(d.getName().endsWith("SinhVien"))
			return ObjectStreamClass.lookup(SinhVien.class);
		return d;
	}
}
public class Main{
	public static void main(String[] args) throws IOException,ClassNotFoundException{
		Doc in=new Doc(new BufferedInputStream(new FileInputStream("SV.in")));
		ArrayList<SinhVien> a=(ArrayList<SinhVien>)in.readObject();
		StringBuilder o=new StringBuilder();
		for(SinhVien x:a)
			o.append(x).append("\n");
		System.out.print(o);
	}
}

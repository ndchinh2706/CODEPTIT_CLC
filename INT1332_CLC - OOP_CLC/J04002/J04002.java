import java.util.*;
class Rectange{
	private double width,height;
	private String color;
	public Rectange(){
		width=height=1;
	}
	public Rectange(double width,double height,String color){
		this.width=width;
		this.height=height;
		this.color=color;
	}
	public double getWidth(){
		return width;
	}
	public void setWidth(double width){
		this.width=width;
	}
	public double getHeight(){
		return height;
	}
	public void setHeight(double height){
		this.height=height;
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color){
		this.color=color;
	}
	public double findArea(){
		return width*height;
	}
	public double findPerimeter(){
		return 2*(width+height);
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		long w=sc.nextLong(),h=sc.nextLong();
		String c=sc.next().toLowerCase();
		if(w<=0||h<=0){
			System.out.println("INVALID");
			return;
		}
		Rectange r=new Rectange(w,h,Character.toUpperCase(c.charAt(0))+c.substring(1));
		System.out.println((long)r.findPerimeter()+" "+(long)r.findArea()+" "+r.getColor());
	}
}

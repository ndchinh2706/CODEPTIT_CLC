import java.util.*;
class Point{
	private double x,y;
	public Point(){
	}
	public Point(double x,double y){
		this.x=x;
		this.y=y;
	}
	public Point(Point p){
		x=p.x;
		y=p.y;
	}
	public double getX(){
		return x;
	}
	public double getY(){
		return y;
	}
	public double distance(Point p){
		return Math.sqrt((x-p.x)*(x-p.x)+(y-p.y)*(y-p.y));
	}
	public static double distance(Point a,Point b){
		return a.distance(b);
	}
	public String toString(){
		return x+" "+y;
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		StringBuilder o=new StringBuilder();
		while(t-->0){
			Point a=new Point(sc.nextDouble(),sc.nextDouble()),b=new Point(sc.nextDouble(),sc.nextDouble());
			o.append(String.format(Locale.US,"%.4f",a.distance(b))).append("\n");
		}
		System.out.print(o);
	}
}

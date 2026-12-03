import java.io.*;
import java.nio.file.*;
public class Main{
	public static void main(String[] a) throws IOException{
		System.out.write(Files.readAllBytes(Paths.get("Hello.txt")));
		System.out.flush();
	}
}

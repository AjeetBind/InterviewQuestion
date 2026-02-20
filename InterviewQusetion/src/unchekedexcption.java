import java.io.FileInputStream;
import java.io.IOException;

public class unchekedexcption {

	public static void main(String[] args) {
		try {
		    FileInputStream fis = new FileInputStream("config.properties");
		} catch (IOException e) {
		    System.out.println("Config file missing or unreadable");
		}
	}
	
 
}

package Utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ReadpropertyFile {

	public static void main(String[] args) throws IOException {
	 FileReader fr= new FileReader("C:\\Users\\armaan\\eclipse-workspace1\\LearnFramework\\src\\test\\resources\\configfiles\\config.properties");
	 Properties prop= new Properties();
	 FileReader lfr= new FileReader("C:\\Users\\armaan\\eclipse-workspace1\\LearnFramework\\src\\test\\resources\\configfiles\\locator.properties");
	 Properties loc= new Properties();
	 prop.load(fr);
	 loc.load(lfr);
	 System.out.println(prop.getProperty("browser"));
	 System.out.println(prop.getProperty("testurl"));
	 

	}

}

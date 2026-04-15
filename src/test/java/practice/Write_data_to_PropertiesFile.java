package practice;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import generic_utility.ipathutility;
public class Write_data_to_PropertiesFile {

	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream(ipathutility.propertiespath);
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty("mobile", "6363965215");
		FileOutputStream fos=new FileOutputStream(ipathutility.propertiespath);
		prop.store(fos, "mobile number added");
		System.out.println("execution done");
		
		
	}

}

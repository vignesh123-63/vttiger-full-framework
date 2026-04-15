package generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

 
/**
 *This is a utility class deals with properties file.
 */
public class Propertiesutility {
	
	/**
	 * This is a generic method which deals with the properties files
	 * @param key
	 * @return
	 * @throws IOException
	 */

	public String getDataFromProperties(String key) throws IOException{
		
		FileInputStream fis= new FileInputStream(ipathutility.propertiespath);
		Properties prop = new Properties();
		prop.load(fis);
		 String value = prop.getProperty(key);
		return value;
		
		
		

	}
	/**
	 * this method is used to set data to the properties file.
	 * 
	 * @param Key
	 * @param value
	 * @param comment
	 * @return
	 * @throws IOException
	 */
	public String WriteDataFromProperties(String Key,String value,String comment) throws IOException {
		FileInputStream fis= new FileInputStream(ipathutility.propertiespath);
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty("Key", "value");
		FileOutputStream fos=new FileOutputStream(ipathutility.propertiespath);
		prop.store(fos, "comment");
		
		return null;
	}
	

}

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;

public class ReaddataFromPropertiyfile {
	
	@Test
	
public String getDataFromPropertiesFile(String key) throws IOException
	
	{
//		
//		FileInputStream fis=new FileInputStream("src/test/resources/commondata1.properties");
//		Properties pobj=new Properties();
//		pobj.load(fis);
//		String data=pobj.getProperty(key);
//		return data;
		
 String Browser=System.getProperty("browser");  //to get inputs from cmd
 String Url=System.getProperty("url");
 String UserName=System.getProperty("un");		
 String PWD=System.getProperty("pwd");
 System.out.println(Browser);
 System.out.println(Url);
 System.out.println(UserName);
 System.out.println(PWD);
 
 System.out.println("hii");
 
// WebDriver driver=null;
// if(Browser.equalsIgnoreCase("chrome"))
// {
//	 driver=new ChromeDriver();
// }
// 
// System.out.println(Browser);
	}

}
     
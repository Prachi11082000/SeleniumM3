package GenericPropertiFileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiFileUtility {

	public String fetchdatafrompropertyfile(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/CommanData.properties");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;

	}
			public void writeBackDatatoPropertyfile(String key, String value) throws Exception {
				FileInputStream fis = new FileInputStream("./src/test/resources/CommanData.properties");
				Properties p = new Properties();
				p.load(fis);
				p.put(key, value);
				FileOutputStream fos = new FileOutputStream("./src/test/resources/CommanData.properties");
				p.store(fos, "property file updated");
			

}
}

package GenericPropertiFileUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class JsonFileUtility {
	public class FetchDataFromJsonFile {
		@Test
		public void jsonfile() throws FileNotFoundException, IOException, ParseException {
			//convert physical json file to the java object
			JSONParser parse=new JSONParser();
			Object obj = parse.parse(new FileReader("./src/test/resources/V_tigerjson.txt"));
			
			//from java obj to json obj
			JSONObject js=(JSONObject)obj;
			String data = js.get("url").toString();
			System.out.println(data);
		}
}
}
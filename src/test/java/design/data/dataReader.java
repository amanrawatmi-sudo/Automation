package design.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
// This utility file is created only once then can be used all tests
public class dataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException
	{
		// Read Json to string
		
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("User.dir")+"src//test//java//design//data//purchaseOrder.json"), StandardCharsets.UTF_8);
		
		// String to json : Jackson data bind
		ObjectMapper mapper = new ObjectMapper();
		// Using ObjectMapper class object to use its method called readValue that can read the string and convert it into hashmap
		//jsonContent, new TypeReference<List<HashMap<String,String>>> :- In this first value is our file that we are converting json to string and second is the output file that we will get : a list of hashmap
		// we will get like this :- {{map}, {map1}}
		
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		} );
		return data;
	}

}

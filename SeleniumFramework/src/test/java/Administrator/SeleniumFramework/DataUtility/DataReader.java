package Administrator.SeleniumFramework.DataUtility;

import java.util.List;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public List<HashMap<String,String>> jsontoHashmap() throws IOException
	{
		File f=new File(System.getProperty("user.dir")+"\\src\\test\\java\\Administrator\\SeleniumFramework\\DataUtility\\DataReader.json");
		String content= FileUtils.readFileToString(f,StandardCharsets.UTF_8);
		
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(content,new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
	
}

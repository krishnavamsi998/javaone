package Ztesting;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.List;
import Ztesting.JsonStructure.LeetcodeEntry;
public class JsonParser {
    public static void main(String[] args) {
        String filePath = "Ztesting\\input.json";  // Change this to your actual file path

        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // Read the JSON file and map it to a List of Question objects
            List<LeetcodeEntry> entries = objectMapper.readValue(new File(filePath), new TypeReference<List<LeetcodeEntry>>(){});
            HTMLManipulator.generateHtml(entries);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

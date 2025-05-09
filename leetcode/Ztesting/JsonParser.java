package Ztesting;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.List;
import Ztesting.JsonStructure.LeetcodeEntry;
public class JsonParser {
    public static void main(String[] args) {

        File inputFolder = new File("Ztesting\\websiteInputJsons");
        File outputFolder = new File("Ztesting\\websiteOutputHtmls");
        for(File fileName : inputFolder.listFiles()) {
            String relativePathForOutput = outputFolder.getPath() + "\\"+ fileName.getName().substring(0, fileName.getName().indexOf('.')) + ".html";
            createHtml(fileName, relativePathForOutput);
        }
    }

    private static void createHtml(File jsonFile, String relativePathForOutput) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // Read the JSON file and map it to a List of Question objects
            List<LeetcodeEntry> entries = objectMapper.readValue(jsonFile, new TypeReference<List<LeetcodeEntry>>(){});
            HTMLManipulator.generateHtml(entries, relativePathForOutput);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

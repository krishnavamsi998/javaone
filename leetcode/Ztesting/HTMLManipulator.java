package Ztesting;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import Ztesting.JsonStructure.LeetcodeEntry;

public class HTMLManipulator {

    public static void generateHtml(List<LeetcodeEntry> entries, String relativePathForOutput) {
        try {
            // Load the HTML document
            File inputFile = new File("Ztesting\\index3.html");
            Document doc = Jsoup.parse(inputFile, "UTF-8");

            int index = 1;
            for(LeetcodeEntry entry : entries) {
                updateDoc(entry, index, doc);
                index++;
            }

            // Save the updated document using Java NIO
            String outputHtml = doc.html();
            Files.write(Paths.get(relativePathForOutput), outputHtml.getBytes("UTF-8"));

            System.out.println("HTML file has been updated successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void updateDoc(LeetcodeEntry entry, int index, Document doc) {
        String questionName = entry.getQuestion();
        String leetcodeLink = entry.getLeetcodeLink();
        String code = entry.getCode();

        // New Question and Solution details
        String indexQuestionName = "question " + index + ": " + questionName;
        String indexQuestionId = "question" + index;
        String indexQuestionLeetcodeLink = leetcodeLink;

        String indexQuestionSolutionId = "solution" + index;
        String indexQuestionSolutionCode = code;


        // Add a new entry to the index section
        Element indexSection = doc.getElementById("index");
        Element newIndexLink = new Element("a").attr("href", "#" + indexQuestionSolutionId).attr("id", indexQuestionId).text(indexQuestionName);
        Element newLeetcodeLink = new Element("a").attr("href", indexQuestionLeetcodeLink).attr("target", "_blank")
                .addClass("goToIndex")
                .attr("style", "background-color: darkgreen;")
                .text("link");
        indexSection.appendChild(newIndexLink);
        indexSection.appendChild(newLeetcodeLink);
        indexSection.appendChild(new Element("br"));

        // Add a new solution section
        Element solutionsSection = doc.getElementById("solutions");
        Element indexQuestionSolution = new Element("div")
                .addClass("solution")
                .attr("id", indexQuestionSolutionId);
        Element solutionHeader = new Element("h3").text(questionName);

        // Create the "goToIndex" link as a separate element
        Element goToIndexLink = new Element("a")
                .attr("href", "#" + indexQuestionId)
                .addClass("goToIndex")
                .text("goToIndex");

        Element goToLeetcodeLink = new Element("a")
                .attr("href", indexQuestionLeetcodeLink)
                .addClass("goToIndex")
                .attr("target", "_blank")
                .attr("style", "background-color: lightgreen;")
                .text("link");

        // Append the "goToIndex" link to the header (h3)
        solutionHeader.appendChild(goToIndexLink);
        solutionHeader.appendChild(goToLeetcodeLink);
        indexQuestionSolution.appendChild(solutionHeader);

        // Add the Java code inside a <pre><code> block for syntax highlighting
        indexQuestionSolution.appendChild(new Element("pre")
                .appendChild(new Element("code").addClass("language-java").text(indexQuestionSolutionCode)));

        solutionsSection.appendChild(indexQuestionSolution);
    }
}

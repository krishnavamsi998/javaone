package Ztesting;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class Meta {

    // Hardcoded Input & Output Paths
    private static final String INPUT_CSV = "/home/krishna-vamsi/coding/javaone/LeetcodeModule/src/main/java/ZMetaDSA/all.csv";
    private static final String OUTPUT_DIR = "/home/krishna-vamsi/coding/javaone/LeetcodeModule/src/main/java/ZMetaDSA/";

    // Structure to hold problem info
    static class Problem {
        String id;
        String url;
        String title;
        String difficulty;
        float acceptance;
        float frequency;

        Problem(String id, String url, String title, String difficulty, float acceptance, float frequency) {
            this.title = title;
            this.difficulty = difficulty;
            this.frequency = frequency;
            this.id = id;
            this.url = url;
            this.acceptance = acceptance;
        }
    }

    public static void main(String[] args) {
        try {
            List<Problem> problems = readCsv(INPUT_CSV);

            // segregate by difficulty
            List<Problem> easy = filterAndSort(problems, "Easy");
            List<Problem> medium = filterAndSort(problems, "Medium");
            List<Problem> hard = filterAndSort(problems, "Hard");

            // make sure output folder exists
            Files.createDirectories(Paths.get(OUTPUT_DIR));

//            writeCsvFrequencySorted(easy, OUTPUT_DIR + "FrequencySorted/" + "MetaFrequencySortedEasy.md");
//            writeCsvFrequencySorted(medium, OUTPUT_DIR + "FrequencySorted/"+ "MetaFrequencySortedMedium.md");
//            writeCsvFrequencySorted(hard, OUTPUT_DIR + "FrequencySorted/"+ "MetaFrequencySortedHard.md");

            writeCsv(easy, OUTPUT_DIR + "MetaEasy.md");
            writeCsv(medium, OUTPUT_DIR + "MetaMedium.md");
            writeCsv(hard, OUTPUT_DIR + "MetaHard.md");

//            writeCsvProblemUrlOnly(easy, OUTPUT_DIR + "UrlOnly/" + "MetaEasy.md");
//            writeCsvProblemUrlOnly(medium, OUTPUT_DIR + "UrlOnly/" + "MetaMedium.md");
//            writeCsvProblemUrlOnly(hard, OUTPUT_DIR + "UrlOnly/" + "MetaHard.md");



            System.out.println("CSV files generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Read CSV into objects
    private static List<Problem> readCsv(String filePath) throws IOException {
        List<Problem> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                // Expecting CSV format: Title,Difficulty,Frequency
                String[] parts = line.split(",");

                if (parts.length < 3) continue;

                String id = parts[0].trim();
                String url = parts[1].trim();
                String title = parts[2].trim();
                String difficulty = parts[3].trim();
                float acceptance = Float.parseFloat(parts[4].trim().substring(0, parts[4].trim().length() - 1));
                float freq = Float.parseFloat(parts[5].trim().substring(0, parts[5].trim().length() - 1));

                list.add(new Problem(id, url, title, difficulty, acceptance, freq));
            }
        }

        return list;
    }

    // Filter by difficulty and sort by frequency (DESC)
    private static List<Problem> filterAndSort(List<Problem> problems, String difficulty) {
        return problems.stream()
                .filter(p -> p.difficulty.equalsIgnoreCase(difficulty))
                .sorted((a, b) -> Float.compare(b.frequency, a.frequency))
                .collect(Collectors.toList());
    }

    private static List<Problem> filterAndAcceptanceSort(List<Problem> problems, String difficulty) {
        return problems.stream()
                .filter(p -> p.difficulty.equalsIgnoreCase(difficulty))
                .sorted((a, b) -> Float.compare(b.acceptance, a.acceptance))
                .collect(Collectors.toList());
    }

    private static void writeCsv(List<Problem> list, String outputFile) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Title,Difficulty,Frequency");

            for (Problem p : list) {
                pw.println(p.id + "," + p.url + " ," + p.title + "," + p.difficulty + "," + p.acceptance + "," + p.frequency);
            }
        }
    }
    // Write result into CSV
    private static void writeCsvFrequencySorted(List<Problem> list, String outputFile) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Title,Difficulty,Frequency");

            for (Problem p : list) {
                pw.println(p.title + "," + p.url + ", " + p.frequency);
            }
        }
    }

    private static void writeCsvProblemNameOnly(List<Problem> list, String outputFile) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Title,Difficulty,Frequency");

            for (Problem p : list) {
                pw.println(p.title);
            }
        }
    }

    private static void writeCsvProblemUrlOnly(List<Problem> list, String outputFile) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {

            for (Problem p : list) {
                pw.println(p.url);
            }
        }
    }

    private static void writeCsvAcceptanceSorted(List<Problem> list, String outputFile) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Title,Difficulty,Frequency");

            for (Problem p : list) {
                pw.println(p.title + "," + p.url + "," + p.difficulty + "," + p.frequency);
            }
        }
    }
}

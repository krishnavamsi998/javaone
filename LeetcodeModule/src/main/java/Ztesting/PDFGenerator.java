package Ztesting;


import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PDFGenerator {
    public static void main(String[] args) throws IOException {
        PDDocument d = new PDDocument();

        try (PDDocument doc = new PDDocument()) {
            // Pages
            PDPage indexPage = new PDPage();
            PDPage questionPage1 = new PDPage();
            PDPage questionPage2 = new PDPage();
            PDPage questionPage3 = new PDPage();

            doc.addPage(indexPage);
            doc.addPage(questionPage1);
            doc.addPage(questionPage2);
            doc.addPage(questionPage3);

            List<PDPage> questionPages = List.of(questionPage1, questionPage2, questionPage3);

            // === Index Page ===
            try (PDPageContentStream contentStream = new PDPageContentStream(doc, indexPage)) {
                contentStream.beginText();
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);
                contentStream.newLineAtOffset(50, 700);
                contentStream.showText("Index Page:");
                contentStream.endText();

                int y = 670;
                for (int i = 0; i < 3; i++) {
                    String text = (i + 1) + ". Question " + (char) ('A' + i);
                    addLinkAnnotation(doc, indexPage, questionPages.get(i), text, 50, y);
                    y -= 30;
                }
            }

            // === Question Pages ===
            for (int i = 0; i < 3; i++) {
                try (PDPageContentStream cs = new PDPageContentStream(doc, questionPages.get(i))) {
                    cs.beginText();
                    cs.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);
                    cs.newLineAtOffset(50, 700);
                    cs.showText("Question " + (char) ('A' + i));
                    cs.endText();

                    // Add link back to index
                    addLinkAnnotation(doc, questionPages.get(i), indexPage, "Back to Index", 50, 100);
                }
            }

            // Save to file
            doc.save("SimpleLinkedPDF.pdf");
            System.out.println("PDF created: SimpleLinkedPDF.pdf");
        }
    }

    private static void addLinkAnnotation(PDDocument doc, PDPage fromPage, PDPage toPage, String text, float x, float y) throws IOException {
        // Draw text
        try (PDPageContentStream contentStream = new PDPageContentStream(doc, fromPage, PDPageContentStream.AppendMode.APPEND, true)) {
            contentStream.beginText();
            contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);
            contentStream.newLineAtOffset(x, y);
            contentStream.showText(text);
            contentStream.endText();
        }

        // Create destination
        PDPageDestination dest = new PDPageFitDestination();
        dest.setPage(toPage);

        PDActionGoTo action = new PDActionGoTo();
        action.setDestination(dest);

        // Create link annotation
        PDAnnotationLink link = new PDAnnotationLink();
        PDRectangle position = new PDRectangle();
        position.setLowerLeftX(x);
        position.setLowerLeftY(y);
        position.setUpperRightX(x + 150);
        position.setUpperRightY(y + 15);
        link.setRectangle(position);
        link.setAction(action);

        PDBorderStyleDictionary border = new PDBorderStyleDictionary();
        border.setWidth(0); // No border
        link.setBorderStyle(border);

        List annotations = fromPage.getAnnotations();
        annotations.add(link);
    }
}

package pdfFiles;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class ReadPDF {

    public static void main(String[] args) throws IOException {

        //Load pdf document
        File pdfFile = new File("src/main/resources/String.pdf");

        //Load pdf document
        PDDocument document = PDDocument.load(pdfFile);

        PDFTextStripper pdfTextStripper = new PDFTextStripper();
        String text = pdfTextStripper.getText(document);

        document.close();
        System.out.println(text);
    }
}

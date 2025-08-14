package pdfFiles;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;

public class CreatePDF {

    public static void main(String[] args) throws IOException {

        //create a new pdf document
        PDDocument document = new PDDocument();

        //create a new page
        PDPage page = new PDPage(PDRectangle.A4);

        document.addPage(page);

        //Create content stream
        PDPageContentStream contentStream = new PDPageContentStream(document, page);

        //Font & Size
        contentStream.setFont(PDType1Font.COURIER, 14); //2.x

        contentStream.beginText();
        contentStream.newLineAtOffset(50, 700);
        contentStream.showText("Hello, welcome to pdf box...");

        contentStream.close();

        //save pdf document
        document.save("src/main/resources/newString.pdf");

        document.close();

        System.out.println("PDF created successfully.....");
    }
}

package xmlFiles;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class ReadXMLFile {

    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        File xmlFile = new File("src/main/resources/employees.xml");
        Document document = builder.parse(xmlFile);

        // Normalize XML structure
        document.getDocumentElement().normalize();

        // Extract root element
        Element root = document.getDocumentElement();
        System.out.println("Root element: " + root.getTagName());

        NodeList nodeList = root.getChildNodes();

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                String tagName = element.getTagName();
                String textContent = element.getTextContent().trim();

                System.out.println("Tag Name: " + tagName);
                System.out.println("Text Content: " + textContent);
            }
        }
    }
}

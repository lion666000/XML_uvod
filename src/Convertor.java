import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Convertor {
    public static void main(String[] args) throws Exception {
        var db = DocumentBuilderFactory.newInstance();
        var builder = db.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("kontakty");
        doc.appendChild(root);

        Path inputFile = Path.of("kontakty.csv");

        ArrayList<Element> list = new ArrayList<>();

        int row = 1;

        try {

            try (BufferedReader reader = Files.newBufferedReader(inputFile)
            ) {

                for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                    if (row != 1) {
                        StringBuilder liner = new StringBuilder(line);

                        Element kontakt = doc.createElement("kontakt");

                        //------------------------------------------------------------------------------------------Name

                        StringBuilder name = new StringBuilder(liner.substring(0, liner.indexOf(",")));
                        liner.delete(0, liner.indexOf(",")+1);

                        Element jmeno = doc.createElement("jmeno");
                        jmeno.appendChild(doc.createTextNode(name.toString()));

                        //---------------------------------------------------------------------------------------Surname

                        StringBuilder surname = new StringBuilder(liner.substring(0, liner.indexOf(",")));
                        liner.delete(0, liner.indexOf(",")+1);

                        Element prijmeni = doc.createElement("prijmeni");
                        prijmeni.appendChild(doc.createTextNode(surname.toString()));

                        //-----------------------------------------------------------------------------------------Email

                        StringBuilder EMAIL = new StringBuilder(liner.substring(0, liner.indexOf(",")));
                        liner.delete(0, liner.indexOf(",")+1);

                        Element email = doc.createElement("email");
                        email.appendChild(doc.createTextNode(EMAIL.toString()));

                        //---------------------------------------------------------------------------------------Telefon

                        StringBuilder Tel = new StringBuilder(liner.substring(0, liner.length()));
                        liner.delete(0, liner.length());

                        Element telefon = doc.createElement("telefon");
                        telefon.appendChild(doc.createTextNode(Tel.toString()));

                        //----------------------------------------------------------------------------------------------

                        kontakt.appendChild(jmeno);
                        kontakt.appendChild(prijmeni);
                        kontakt.appendChild(email);
                        kontakt.appendChild(telefon);

                        root.appendChild(kontakt);


                    }
                    row++;

                }

                Transformer transformer = TransformerFactory.newInstance().newTransformer();


                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

                transformer.transform(new DOMSource(doc), new StreamResult("kontakty_(Converted).xml"));
            }
        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru:");
            e.printStackTrace();
        }
    }
}

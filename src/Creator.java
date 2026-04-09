import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class Creator {
    public static void main(String[] args) throws Exception {
        var db = DocumentBuilderFactory.newInstance();
        var builder = db.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("studenti");
        doc.appendChild(root);

        Element student = doc.createElement("student");

        Element jmeno = doc.createElement("jmeno");
        jmeno.appendChild(doc.createTextNode("Jan"));

        Element vek = doc.createElement("vek");
        vek.appendChild(doc.createTextNode("18"));

        student.appendChild(jmeno);
        student.appendChild(vek);
        root.appendChild(student);

        Transformer transformer = TransformerFactory.newInstance().newTransformer();


        // --- THIS IS THE KEY PART FOR STRUCTURING ---
        // Enable indentation
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        // Set the number of spaces for indentation (e.g., 4 spaces)
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        // --------------------------------------------

        transformer.transform(new DOMSource(doc), new StreamResult("vystup.xml"));
    }
}

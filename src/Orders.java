import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.util.Scanner;

public class Orders {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        var db = DocumentBuilderFactory.newInstance();
        var builder = db.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("objednavky");
        doc.appendChild(root);


        boolean run =  true;

        int id = 0;

        while (run) {
            System.out.println("1 - nová obědnávka");
            System.out.println("2 - konec");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    int pocetProduktu = 0;

                    id++;
                    Element objednavka = doc.createElement("objednavka");
                    objednavka.setAttribute("id", Integer.toString(id));

                    Element zakaznik = doc.createElement("zakaznik");

                    System.out.println("Jméno: ");
                    String name = sc.nextLine();
                    Element jmeno = doc.createElement("jmeno");
                    jmeno.appendChild(doc.createTextNode(name));
                    zakaznik.appendChild(jmeno);

                    System.out.println("Příjmení: ");
                    String surname = sc.nextLine();
                    Element prijmeni = doc.createElement("prijmeni");
                    jmeno.appendChild(doc.createTextNode(surname));
                    zakaznik.appendChild(prijmeni);

                    objednavka.appendChild(zakaznik);

                    while (objednavka.getChildNodes().getLength() > 0) {}

                    break;
                case 2:
                    run = false;
                    break;
            }
        }




        Element student = doc.createElement("student");

        Element jmeno = doc.createElement("jmeno");
        jmeno.appendChild(doc.createTextNode("Jan"));

        Element vek = doc.createElement("vek");
        vek.appendChild(doc.createTextNode("18"));

        student.appendChild(jmeno);
        student.appendChild(vek);
        root.appendChild(student);







        Transformer transformer = TransformerFactory.newInstance().newTransformer();

        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

        transformer.transform(new DOMSource(doc), new StreamResult("vystup.xml"));
    }
}

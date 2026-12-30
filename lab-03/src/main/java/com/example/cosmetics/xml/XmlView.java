package com.example.cosmetics.xml;

import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.entity.Product;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import java.io.StringWriter;
import java.util.List;

public class XmlView {

    private static Document createDocument() throws Exception {
        Document doc = DocumentBuilderFactory
                .newInstance()
                .newDocumentBuilder()
                .newDocument();

        doc.appendChild(doc.createProcessingInstruction(
                "xml-stylesheet",
                "type=\"text/xsl\" href=\"/xsl/catalog.xsl\""
        ));

        return doc;
    }

    private static void add(
            Document doc,
            Element parent,
            String name,
            Object value) {

        Element element = doc.createElement(name);

        element.setTextContent(
                value == null ? "" : value.toString()
        );

        parent.appendChild(element);
    }

    private static Element productElement(
            Document doc,
            Product product) {

        Element root = doc.createElement("product");

        add(doc, root, "id", product.getId());
        add(doc, root, "name", product.getName());
        add(doc, root, "category", product.getCategory());
        add(doc, root, "price", product.getPrice());
        add(doc, root, "quantity", product.getQuantity());
        add(doc, root, "brandId", product.getBrand().getId());
        add(doc, root, "brandName", product.getBrand().getName());

        return root;
    }

    private static Element brandElement(
            Document doc,
            Brand brand) {

        Element root = doc.createElement("brand");

        add(doc, root, "id", brand.getId());
        add(doc, root, "name", brand.getName());
        add(doc, root, "country", brand.getCountry());
        add(doc, root, "description", brand.getDescription());

        return root;
    }

    public static String products(
            List<Product> products,
            boolean list) {

        try {
            Document doc = createDocument();

            if (list) {
                Element root = doc.createElement("products");
                doc.appendChild(root);

                for (Product p : products) {
                    root.appendChild(productElement(doc, p));
                }
            } else {
                doc.appendChild(productElement(doc, products.get(0)));
            }

            return serialize(doc);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Ошибка формирования XML товаров", e);
        }
    }

    public static String brands(
            List<Brand> brands,
            boolean list) {

        try {
            Document doc = createDocument();

            if (list) {
                Element root = doc.createElement("brands");
                doc.appendChild(root);

                for (Brand b : brands) {
                    root.appendChild(brandElement(doc, b));
                }
            } else {
                doc.appendChild(brandElement(doc, brands.get(0)));
            }

            return serialize(doc);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Ошибка формирования XML брендов", e);
        }
    }

    private static String serialize(Document doc) throws Exception {
        Transformer transformer = TransformerFactory
                .newInstance()
                .newTransformer();

        transformer.setOutputProperty(
                OutputKeys.ENCODING, "UTF-8"
        );

        transformer.setOutputProperty(
                OutputKeys.INDENT, "yes"
        );

        StringWriter writer = new StringWriter();

        transformer.transform(
                new DOMSource(doc),
                new StreamResult(writer)
        );

        return writer.toString();
    }
}

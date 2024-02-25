/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package measurej2.Utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 *
 * @author dima
 */
public class XML_DATA {
    private final String FileName;
    public XML_DATA(String fileName){
        FileName=fileName;
        
    }
    
    public void write_HashMap(HashMap data){
        try {
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder(); 
            Document doc = docBuilder.newDocument();
            Element rootElement = doc.createElement(FileName);
            doc.appendChild(rootElement);
             // Проход по HashMap и создание элементов для каждой пары ключ-значение
            for (Object key : data.keySet()) {
                Element entry = doc.createElement("entry");
                rootElement.appendChild(entry);

                Element keyElement = doc.createElement("key");
                keyElement.appendChild(doc.createTextNode((String) key));
                entry.appendChild(keyElement);

                Element valueElement = doc.createElement("value");
                valueElement.appendChild(doc.createTextNode((String) data.get(key)));
                entry.appendChild(valueElement);
                try ( // Запись документа в файл
                     FileOutputStream fileOut = new FileOutputStream(DiskUtils.CurrentDirectory.Get()+"//"+FileName+".xml")) {
                    javax.xml.transform.TransformerFactory.newInstance().newTransformer().transform(
                            new javax.xml.transform.dom.DOMSource(doc),
                            new javax.xml.transform.stream.StreamResult(fileOut)
                    );  }
            }
            
        } catch (ParserConfigurationException | FileNotFoundException | TransformerException ex) {
            Logger.getLogger(XML_DATA.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(XML_DATA.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public HashMap read_HashMap(){
        HashMap<String, String> result = new HashMap<>();
        try {
            File file = new File(DiskUtils.FilesUtils.CurrentDir()+"//"+FileName+".xml");
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.parse(file);
            // Получение корневого элемента
            Element rootElement = doc.getDocumentElement();

            // Создание HashMap
            
            // Получение списка элементов entry
            NodeList entryList = rootElement.getElementsByTagName("entry");

            // Проход по списку элементов entry и добавление пар ключ-значение в HashMap
            for (int i = 0; i < entryList.getLength(); i++) {
                Element entry = (Element) entryList.item(i);
                Element keyElement = (Element) entry.getElementsByTagName("key").item(0);
                Element valueElement = (Element) entry.getElementsByTagName("value").item(0);
                String key = keyElement.getTextContent();
                String value = valueElement.getTextContent();
                result.put(key, value);
            }
            
        } catch (ParserConfigurationException | SAXException | IOException ex) {
            Logger.getLogger(XML_DATA.class.getName()).log(Level.SEVERE, null, ex);
        }
        return result;
    }
}

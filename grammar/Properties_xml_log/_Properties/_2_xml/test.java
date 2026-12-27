package Properties_xml_log._Properties._2_xml;

import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.util.List;

public class test {
    static void main() throws Exception {
        SAXReader saxReader=new SAXReader();

        Document document= saxReader.read("grammar\\Properties_xml_log\\_Properties\\_2_xml\\a.xml");

        Element root= document.getRootElement();
        System.out.println(root.getName());

        List<Element> list=root.elements();
        for (Element element : list) {
            System.out.println(element.getName());
        }


        Element p= root.element("people");
        System.out.println(p.getName());

        // 如果下面有多个子元素 默认获取第一个
        Element user=root.element("user");
        System.out.println(user.elementText("name"));

        System.out.println(user.attributeValue("id"));
        Attribute id = user.attribute("id");
        System.out.println(id.getName());
        System.out.println(id.getValue());


        List<Attribute> attributes = user.attributes();
        for (Attribute attribute : attributes) {
            System.out.println(attribute.getName() + "=" + attribute.getValue());
        }


        System.out.println(user.elementText("name"));
        System.out.println(user.elementText("地址"));
        System.out.println(user.elementText("password"));

        Element data = user.element("data");
        System.out.println(data.getText());
        System.out.println(data.getTextTrim()); // 取出文本去除前后空格
    }
}

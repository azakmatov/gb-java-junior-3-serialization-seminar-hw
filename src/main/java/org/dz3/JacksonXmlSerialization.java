package org.dz3;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class JacksonXmlSerialization {

    public static String serializeToXml(Student student) throws Exception {
        XmlMapper xmlMapper = new XmlMapper();
        return xmlMapper.writeValueAsString(student);
    }

    public static Student deserializeFromXml(String xml) throws Exception {
        XmlMapper xmlMapper = new XmlMapper();
        return xmlMapper.readValue(xml, Student.class);
    }

    public static void main(String[] args) throws Exception {
        Student student = new Student("John Doe", 20, 3.8);
        String xml = serializeToXml(student);
        System.out.println("Serialized XML: \n" + xml);

        Student deserializedStudent = deserializeFromXml(xml);
        System.out.println("Deserialized student: " + deserializedStudent.getName());
    }
}


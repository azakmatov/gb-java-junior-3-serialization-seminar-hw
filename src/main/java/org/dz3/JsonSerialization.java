package org.dz3;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonSerialization {

    public static String serializeToJson(Student student) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(student);
    }

    public static Student deserializeFromJson(String json) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(json, Student.class);
    }

    public static void main(String[] args) throws Exception {
        Student student = new Student("John Doe", 20, 3.8);
        String json = serializeToJson(student);
        System.out.println("Serialized JSON: \n" + json);

        Student deserializedStudent = deserializeFromJson(json);
        System.out.println("Deserialized student: " + deserializedStudent.getName());
    }
}


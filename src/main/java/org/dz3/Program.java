package org.dz3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) throws IOException {
        List<Student> userList = new ArrayList<>();
        Student user = new Student("Станислав", 37, 3.5);
        userList.add(user);
        userList.add(new Student("Egor", 18, 4));
        userList.add(new Student("Larisa", 17, 5));
        try (FileOutputStream fileOutputStream = new FileOutputStream("studentList.bin")) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {
                objectOutputStream.writeObject(userList);
                System.out.println("Объекты Student были сериализованы.");
            }
        }
        try (FileInputStream fileInputStream = new FileInputStream("studentList.bin");
             ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {
            userList = (List<Student>) objectInputStream.readObject();
            System.out.println("Объекты Student былы десериализованы: " + userList);
        }
        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}

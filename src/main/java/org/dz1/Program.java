package org.dz1;

import java.io.*;

public class Program {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Person man = new Person("Azizbek", 18);
        FileOutputStream fileOutputStream = new FileOutputStream("dz1");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(man);
        objectOutputStream.close();

        FileInputStream fileInputStream = new FileInputStream("dz1");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Person man1 = (Person) objectInputStream.readObject();
        System.out.println(man1);
    }
}

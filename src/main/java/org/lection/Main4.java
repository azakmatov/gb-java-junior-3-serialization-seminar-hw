package org.lection;

import java.io.*;

public class Main4 {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        MyFCs myFCs = new MyFCs("Akmatov", "Azizbek", "Osmonalievich");
        serialObj(myFCs, "ser");
//        System.out.println(myFCs);

        MyFCs myFCs1 = (MyFCs) deSerialObj("ser");
        System.out.println(myFCs1);
    }

    public static void serialObj(Object o, String file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(o);
        objectOutputStream.close();
    }

    public static Object deSerialObj(String file) throws IOException, ClassNotFoundException {
        FileInputStream fileInputStream = new FileInputStream(file);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        return objectInputStream.readObject();
    }

    static class MyFCs implements Serializable {
        private final String lName;
        private final String fName;
        private final String patronymic;

        private static final long serialVersionUID = 1L;

        public MyFCs(String f, String i, String o) {
            lName = f; fName = i; patronymic = o;
        }

        @Override
        public String toString() {
            return String.format("%s %s. %s.", lName,
                    fName.toUpperCase().charAt(0), patronymic.toUpperCase().charAt(0));
        }
    }
}

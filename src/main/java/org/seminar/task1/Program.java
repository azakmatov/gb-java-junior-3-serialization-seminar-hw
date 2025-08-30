package org.seminar.task1;

import java.io.*;

public class Program {
    /**
     * Задача 1.
     * Создать класс UserData с полями String name, int age, int transient, String password
     * Поле password должно быть отмечено ключевым словом transient.
     * Реализовать интерфейс Serializable в вашем классе.
     * В методе main создать экземпляр класса UserData и инициализировать его данными.
     * Сгенерировать этот объект в файл, используя ObjectOutputStream в сочетании с FileOutputStream
     *
     * Задача 2.
     * Десериализовать объект из ранее созданного файла обратно в объект Java, используя ObjectInputStream
     * в сочетании с FileInputStream
     * Вывести данные десериализованного объекта userData
     * Сравнить данные до сериализации и после десериализации, особенно обратить внимание на поле, помеченные как
     * transient
     * Обсудить, почему это поле не было сохранено после десериализации.
     */
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        UserData user = new UserData("Станислав", 37, "secret");
        try (FileOutputStream fileOutputStream = new FileOutputStream("userdata.bin")) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {
                objectOutputStream.writeObject(user);
                System.out.println("Объект UserData был сериализован.");
            }
        }
        try (FileInputStream fileInputStream = new FileInputStream("userdata.bin");
             ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {
                user = (UserData) objectInputStream.readObject();
                System.out.println("Объект UserData был десериализован: " + user);
//            catch (ClassNotFoundException e) {
//                throw new RuntimeException(e);
//            }
        }
//        catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

        System.out.println("Имя: " + user.getName());
        System.out.println("Возраст: " + user.getAge());
        System.out.println("Пароль (должен быть null, так как transient): " + user.getPassword());
    }
}

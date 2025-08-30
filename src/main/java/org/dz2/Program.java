package org.dz2;

public class Program {
    public static void main(String[] args) {
        PersonDAO dao = new PersonDAO();

        // Добавление
        Person p1 = new Person("Alice", 30);
        dao.addPerson(p1);
        System.out.println("После добавления: " + dao.getPersonById(p1.getId()));

        // Обновление
        dao.updatePerson(p1.getId(), "Alice Updated", 31);
        System.out.println("После обновления: " + dao.getPersonById(p1.getId()));

        // Удаление
        dao.deletePerson(p1.getId());
        Person deleted = dao.getPersonById(p1.getId());
        System.out.println("После удаления: " + (deleted == null ? "Запись удалена" : deleted));

        dao.close();
    }
}

package org.seminar.task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.seminar.task2.ToDoListApp.*;

public class Program {
    public static void main(String[] args) throws FileNotFoundException {
        List<ToDo> tasks;
        File f = new File(FILE_JSON);
        if(f.exists() && !f.isDirectory()){
            tasks = loadTasksFromFile(FILE_JSON);
        } else {
            tasks = prepareTasks();
        }
        ToDoListApp.saveTasksToFile(FILE_JSON, tasks);
        ToDoListApp.saveTasksToFile(FILE_BIN, tasks);
        ToDoListApp.saveTasksToFile(FILE_XML, tasks);

        Scanner scanner = new Scanner(System.in);
        displayTasks(tasks);
        while(true) {
            System.out.println("Выберите действие: ");
            System.out.println("1. Добавить новую задачу");
            System.out.println("2. Отметить задачу как выполненную");
            System.out.println("3. Выйти\n\n");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> ToDoListApp.addNewTask(scanner, tasks);
                case "2" -> ToDoListApp.markTaskAsDone(scanner, tasks);
                case "3" -> {
                    ToDoListApp.saveTasksToFile(FILE_JSON, tasks);
                    ToDoListApp.saveTasksToFile(FILE_BIN, tasks);
                    ToDoListApp.saveTasksToFile(FILE_XML, tasks);
                    System.out.println("Список задач сохранён:");
                    scanner.close();
                    displayTasks(tasks);
                    System.exit(0);
                }
                default -> System.out.println("Некорректный выбор, попробуйте снова.");
            }
            displayTasks(tasks);
        }
    }

    static List<ToDo> prepareTasks() {
        ArrayList<ToDo> list = new ArrayList<>();
        list.add(new ToDo("Сходить в магазин за продуктами"));
        list.add(new ToDo("Сходить на рыбалку с детьми"));
        list.add(new ToDo("Приготовить шашлык с семьёй"));
        return list;
    }
}

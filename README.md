# Домашнее задание: Сериализация в Java

Проект представляет собой решение для задания по сериализации и десериализации объектов в формате JSON и XML с использованием библиотеки Jackson на языке Java.

## Описание проекта

Этот проект демонстрирует использование библиотеки Jackson для сериализации и десериализации объектов в формате JSON и XML. В рамках задания был разработан класс `Student`, который представляет студента с полями `name`, `age` и `gpa`. Проект включает методы для:
- Сериализации объекта в строку JSON и XML.
- Десериализации строки JSON и XML в объект.

В проекте реализованы две основные части:
1. Сериализация и десериализация в JSON с использованием `ObjectMapper`.
2. Сериализация и десериализация в XML с использованием `XmlMapper`.

## Структура проекта

- `Student.java` — класс, представляющий студента.
- `JsonSerialization.java` — класс, отвечающий за сериализацию и десериализацию в формате JSON.
- `JacksonXmlSerialization.java` — класс, отвечающий за сериализацию и десериализацию в формате XML.
- `pom.xml` — файл конфигурации Maven с зависимостями (если используется Maven).

## Используемые технологии

- **Java 17+** — используется для компиляции и выполнения проекта.
- **Jackson** — библиотека для работы с JSON и XML.
    - `jackson-databind` — для сериализации/десериализации JSON.
    - `jackson-dataformat-xml` — для сериализации/десериализации XML.
- **Maven** — для управления зависимостями (если используется).

## Как запустить проект

1. Клонируйте репозиторий на свой компьютер:

   ```bash
   git clone https://github.com/username/serialization-java-homework.git

2. Перейдите в директорию проекта: cd serialization-java-homework

3. Запустите программу:

  - Для JSON-сериализации и десериализации: java org.dz3.JsonSerialization
  - Для XML-сериализации и десериализации: java org.dz3.JacksonXmlSerialization

Пример работы программы
JSON:
 - Программа сериализует объект студента в строку JSON. 
 - Программа десериализует строку JSON обратно в объект.

Пример вывода:
    Serialized JSON:
    {"name":"John Doe","age":20,"gpa":3.8}
    
    Deserialized student: John Doe

XML:
 - Программа сериализует объект студента в строку XML. 
 - Программа десериализует строку XML обратно в объект.

Пример вывода:
    Serialized XML:
    <Student><name>John Doe</name><age>20</age><gpa>3.8</gpa></Student>
    
    Deserialized student: John Doe

Зависимости

Проект использует следующие библиотеки (для Maven):
<dependencies>
<!-- Jackson для работы с JSON -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>2.20.0-rc1</version>
        </dependency>
    
        <!-- Jackson для работы с XML -->
        <dependency>
            <groupId>com.fasterxml.jackson.dataformat</groupId>
            <artifactId>jackson-dataformat-xml</artifactId>
            <version>2.20.0-rc1</version>
        </dependency>
    </dependencies>

Примечания 
  - Для успешной работы десериализации в JSON и XML необходим конструктор без параметров в классе Student. В случае использования только конструктора с параметрами, необходимо использовать аннотации @JsonCreator и @JsonProperty. 
  - Проект не использует базы данных или сторонние фреймворки для обработки данных. Это чисто учебный пример для демонстрации возможностей сериализации в Java.

Лицензия
Этот проект доступен под лицензией MIT. См. файл LICENSE
для подробностей.
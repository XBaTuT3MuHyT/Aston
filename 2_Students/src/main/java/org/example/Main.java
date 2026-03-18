package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> students = loadStudents("data.txt");

        System.out.println(
                students.stream()
                        .peek(System.out::println)
                        .map(Student::getBooks)
                        .flatMap(Collection::stream)
                        .sorted(Comparator.comparingInt(Book::getPages))
                        .distinct()
                        .filter(book -> book.getYear() > 2000)
                        .limit(3)
                        .map(Book::getYear)
                        .findFirst()
                        .map(year -> "Год выпуска найденной книги: " + year)
                        .orElse("Такая книга отсутствует")
        );
    }

    public static List<Student> loadStudents(String fileName) {
        List<Student> result = new ArrayList<>();

        try (InputStream is = Main.class.getClassLoader().getResourceAsStream(fileName);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            if (is == null) throw new FileNotFoundException("Файл не найден: " + fileName);

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");
                String name = parts[0];
                List<Book> books = new ArrayList<>();

                for (int i = 1; i < parts.length; i++) {
                    String[] properties = parts[i].split(";");
                    books.add(new Book(properties[0], Integer.parseInt(properties[1]), Integer.parseInt(properties[2])));
                }
                result.add(new Student(name, books));
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }

        return result;
    }
}
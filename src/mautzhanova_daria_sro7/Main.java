package mautzhanova_daria_sro7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.fillDefaultStudents();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Система учёта студентов ===");
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента");
            System.out.println("3. Найти студента");
            System.out.println("4. Показать всех");
            System.out.println("5. Средняя оценка");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Введите ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Введите имя: ");
                        String name = sc.nextLine();
                        System.out.print("Введите возраст: ");
                        int age = sc.nextInt();
                        System.out.print("Введите оценку: ");
                        double grade = sc.nextDouble();
                        service.addStudent(new Student(id, name, age, grade));
                        System.out.println("Студент добавлен успешно.");
                    }
                    case 2 -> {
                        System.out.print("Введите ID для удаления: ");
                        int id = sc.nextInt();
                        service.removeStudent(id);
                        System.out.println("Студент удалён.");
                    }
                    case 3 -> {
                        System.out.print("Введите имя: ");
                        String name = sc.nextLine();
                        Student s = service.findStudent(name);
                        System.out.println(s);
                    }
                    case 4 -> service.printAll();
                    case 5 -> System.out.println("Средняя оценка: " + service.getAverageGrade());
                    case 0 -> {
                        System.out.println("Программа завершена.");
                        return;
                    }
                    default -> System.out.println("Неверный выбор, попробуйте снова.");
                }
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

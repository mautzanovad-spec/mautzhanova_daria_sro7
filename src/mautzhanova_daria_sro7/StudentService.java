package mautzhanova_daria_sro7;

import java.util.HashMap;

public class StudentService {
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student s) {
        studentMap.put(s.getId(), s);
    }

    public void removeStudent(int id) throws StudentNotFoundException {
        if (!studentMap.containsKey(id)) {
            throw new StudentNotFoundException("Студент с ID " + id + " не найден.");
        }
        studentMap.remove(id);
    }

    public Student findStudent(String name) throws StudentNotFoundException {
        for (Student s : studentMap.values()) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        throw new StudentNotFoundException("Студент с именем " + name + " не найден.");
    }

    public double getAverageGrade() {
        if (studentMap.isEmpty()) return 0.0;
        double sum = 0;
        for (Student s : studentMap.values()) {
            sum += s.getGrade();
        }
        return sum / studentMap.size();
    }

    public void printAll() {
        if (studentMap.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }
        for (Student s : studentMap.values()) {
            System.out.println(s);
        }
    }

    public void fillDefaultStudents() {
        addStudent(new Student(1, "Ерлан", 20, 88.5));
        addStudent(new Student(2, "Данияр", 21, 75.3));
        addStudent(new Student(3, "Айгуль", 19, 92.0));
        addStudent(new Student(4, "Бауыржан", 22, 65.4));
        addStudent(new Student(5, "Айнур", 20, 78.9));
        addStudent(new Student(6, "Арман", 23, 80.0));
        addStudent(new Student(7, "Салтанат", 19, 90.5));
        addStudent(new Student(8, "Нурсултан", 21, 84.2));
        addStudent(new Student(9, "Жансая", 20, 72.3));
        addStudent(new Student(10, "Мади", 22, 68.7));
        addStudent(new Student(11, "Дильназ", 19, 95.1));
        addStudent(new Student(12, "Алихан", 23, 76.8));
        addStudent(new Student(13, "Гульмира", 18, 89.0));
        addStudent(new Student(14, "Руслан", 21, 73.5));
        addStudent(new Student(15, "Айзада", 19, 91.7));
    }
}

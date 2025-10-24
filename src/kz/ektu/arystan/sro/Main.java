package kz.ektu.arystan.sro;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();
        while (true) {
            System.out.println("\n1. Добавить студента");
            System.out.println("2. Удалить студента");
            System.out.println("3. Найти студента");
            System.out.println("4. Показать всех студентов");
            System.out.println("5. Средняя оценка");
            System.out.println("0. Выход");
            System.out.print("Выберите: ");

            int choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Имя: ");
                        String name = scanner.nextLine();
                        System.out.print("Оценка: ");
                        double grade = scanner.nextDouble();
                        service.addStudent(new Student(id, name, grade));
                    }
                    case 2 -> {
                        System.out.print("Введите id: ");
                        int id = scanner.nextInt();
                        service.removeStudent(id);
                    }
                    case 3 -> {
                        System.out.print("Введите имя: ");
                        String name = scanner.nextLine();
                        System.out.println(service.findStudent(name));
                    }
                    case 4 -> service.showStudents();
                    case 5 -> System.out.println("Средняя оценка: " + service.getAverageGrade());
                    case 0 -> {
                        System.out.println("Выход...");
                        return;
                    }
                    default -> System.out.println("Неверный выбор!");
                }
            } catch (StudentNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}

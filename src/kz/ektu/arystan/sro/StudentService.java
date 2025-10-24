package kz.ektu.arystan.sro;
import java.util.*;
public class StudentService {
    private List<Student> students = new ArrayList<>();
    private Map<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student student) {
        students.add(student);
        studentMap.put(student.getId(), student);
    }
    public void removeStudent(int id) throws StudentNotFoundException {
        Student student = studentMap.remove(id);
        if (student == null) throw new StudentNotFoundException("Студент с id=" + id + " не найден!");
        students.remove(student);
    }
    public Student findStudent(String name) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        throw new StudentNotFoundException("Студент с именем " + name + " не найден!");
    }
    public void showStudents() {
        students.forEach(System.out::println);
    }
    public double getAverageGrade() {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0);
    }
}

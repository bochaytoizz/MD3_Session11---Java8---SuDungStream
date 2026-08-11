package session11.SuDungStream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentStreamDemo {
    public static void main(String[] args) {
        // 1. Tạo 10 danh sách sinh viên
        List<Student> students = new ArrayList<>();

        students.add(new Student("An", 20, 8.5));
        students.add(new Student("Bình", 22, 6.0));
        students.add(new Student("Cường", 21, 7.5));
        students.add(new Student("Dung", 23, 9.0));
        students.add(new Student("Hà", 19, 5.5));
        students.add(new Student("Lan", 20, 8.0));
        students.add(new Student("Minh", 22, 6.7));
        students.add(new Student("Ngọc", 21, 7.8));
        students.add(new Student("Phúc", 24, 8.2));
        students.add(new Student("Quỳnh", 20, 4.0));
        

        // 2. Lọc sinh viên có điểm > 7 , sắp xếp theo tên và in ra
        System.out.println("Sinh viên có điểm > 7 ( sắp xếp theo tên ): ");
        students.stream()
                .filter(s -> s.getGrade() > 7.0)           // Lọc
                .sorted(Comparator.comparing(Student::getName))    // Sắp xếp theo tên tăng dần
                .forEach(System.out::println);                     // In
    }
}

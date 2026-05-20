import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String studentId;
    private String name;
    private int score;

    public Student(String studentId, String name, int score) {
        this.studentId = studentId;
        this.name = name;
        this.score = score;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public String judge() {
        if (score >= 60) {
            return "合格";
        }
        return "不合格";
    }

    @Override
    public String toString() {
        return studentId + " | " + name + " | " + score + "点 | " + judge();
    }
}

public class StudentManager {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("学籍番号: ");
        String studentId = scanner.nextLine();

        System.out.print("名前: ");
        String name = scanner.nextLine();

        System.out.print("点数: ");
        int score = Integer.parseInt(scanner.nextLine());

        Student student = new Student(studentId, name, score);
        students.add(student);

        System.out.println("学生を追加しました");
    }

    public static void showStudents() {
        if (students.isEmpty()) {
            System.out.println("学生データがありません");
            return;
        }

        System.out.println("--- 学生一覧 ---");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void searchStudent() {
        System.out.print("検索する名前: ");
        String keyword = scanner.nextLine();

        boolean found = false;

        for (Student student : students) {
            if (student.getName().contains(keyword)) {
                System.out.println("検索結果: " + student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("該当する学生が見つかりません");
        }
    }

    public static void averageScore() {
        if (students.isEmpty()) {
            System.out.println("学生データがありません");
            return;
        }

        int total = 0;

        for (Student student : students) {
            total += student.getScore();
        }

        double average = (double) total / students.size();

        System.out.println("平均点: " + average);
    }

    public static void maxScoreStudent() {

    if (students.isEmpty()) {
        System.out.println("学生データがありません");
        return;
    }

    Student maxStudent = students.get(0);

    for (Student student : students) {

        if (student.getScore() > maxStudent.getScore()) {
            maxStudent = student;
        }
    }

    System.out.println("最高点の学生");
    System.out.println(maxStudent);
}

    public static void deleteStudent() {
        System.out.print("削除する学籍番号: ");
        String studentId = scanner.nextLine();

        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                students.remove(student);
                System.out.println("削除しました");
                return;
            }
        }

        System.out.println("該当する学生が見つかりません");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("===== 学生管理システム =====");
            System.out.println("1. 学生追加");
            System.out.println("2. 一覧表示");
            System.out.println("3. 名前検索");
            System.out.println("4. 平均点表示");
            System.out.println("5. 学生削除");
            System.out.println("6. 最高点表示");
            System.out.println("0. 終了");

            System.out.print("選択してください: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;

                case "2":
                    showStudents();
                    break;

                case "3":
                    searchStudent();
                    break;

                case "4":
                    averageScore();
                    break;

                case "5":
                    deleteStudent();
                    break;

                case "6":
                    maxScoreStudent();
                    break;

                case "0":
                    System.out.println("終了します");
                    return;

                default:
                    System.out.println("無効な入力です");
            }
        }
    }
}

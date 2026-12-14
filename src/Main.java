import java.util.Locale;
import java.util.Objects;

public class Main {
    public static Student getTopStudent(Student[] arr) {
        Objects.requireNonNull(arr, "Student array is required");
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        Objects.requireNonNull(arr, "Student array is required");
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        Objects.requireNonNull(arr, "Student array is required");
        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total = Math.addExact(total, student.getCredits());
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina Omarova", "S01", "Computer Science"),
            new Student("Arman Sapar", "S02", "Software Engineering"),
            new Student("Dana Alieva", "S03", "Big Data Analysis"),
            new Student("Miras Karim", "S04", "Computer Science"),
            new Student("Aruzhan Askar", "S05", "Big Data Analysis")
        };
        double[] grades = {3.9, 3.2, 3.5, 2.8, 3.7};
        int[] credits = {45, 72, 48, 36, 54};
        Course course = new Course("Object-Oriented Programming", "A. Kim", 6);

        System.out.println("STUDENT RECORDS");
        for (int i = 0; i < students.length; i++) {
            Student student = students[i];
            student.updateGPA(grades[i]);
            student.addCredits(credits[i]);
            course.addStudent(student, i);
            System.out.println(student);
        }

        System.out.println("\nCOURSE SUMMARY");
        System.out.println(course);
        System.out.printf(Locale.ROOT, "Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Most credits: " + course.highestCreditStudent().getName());
        System.out.println("\nARRAY ANALYSIS");
        System.out.println("Highest GPA: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}

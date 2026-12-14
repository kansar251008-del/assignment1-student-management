public class StudentTest {
    private static int passed;

    private static void check(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label);
        }
        passed++;
        System.out.println("PASS  " + label);
    }

    private static void rejects(Class<? extends RuntimeException> type, Runnable action, String label) {
        try {
            action.run();
        } catch (RuntimeException error) {
            check(type.isInstance(error), label);
            return;
        }
        throw new AssertionError(label);
    }

    public static void main(String[] args) {
        Student a = new Student("Test A", "01", "Math");
        Student b = new Student("Test B", "02", "CS");
        check(a.getGpa() == 0 && a.getCredits() == 0, "Initial values");
        a.updateGPA(3.5);
        b.setGpa(3.49);
        check(a.isHonors() && !b.isHonors(), "Honors threshold at 3.50");
        b.setGpa(4);
        a.addCredits(25);
        a.addCredits(5);
        b.setCredits(20);
        Course c = new Course("OOP", "Instructor", 3);
        check(c.courseAverageGPA() == 0 && c.highestCreditStudent() == null, "Empty course");
        c.addStudent(a, 1);
        c.addStudent(b, 2);
        check(c.courseAverageGPA() == 3.75, "Average ignores vacant seats");
        check(c.highestCreditStudent() == a, "Most credits");
        Student[] data = {null, a, b};
        check(Main.getTopStudent(data) == b, "Highest GPA");
        check(Main.countHonors(data) == 2, "Honors count");
        check(Main.totalCredits(data) == 50, "Accumulated credits");
        check(Main.getTopStudent(new Student[0]) == null, "Empty array");
        a.updateGPA(4);
        check(Main.getTopStudent(data) == a && c.courseAverageGPA() == 4, "Ties and shared updates");
        rejects(IllegalArgumentException.class, () -> a.setGpa(4.1), "GPA above 4");
        rejects(IllegalArgumentException.class, () -> a.setGpa(Double.NaN), "NaN GPA");
        rejects(IllegalArgumentException.class, () -> a.addCredits(-1), "Negative increment");
        rejects(IllegalArgumentException.class, () -> a.setId(" "), "Blank ID");
        rejects(IllegalArgumentException.class, () -> c.addStudent(null, 0), "Missing student");
        rejects(IndexOutOfBoundsException.class, () -> c.addStudent(a, 3), "Invalid index");
        rejects(IllegalStateException.class, () -> c.addStudent(a, 1), "Occupied seat");
        System.out.println(passed + " checks passed.");
    }
}

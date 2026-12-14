public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()
                || instructor == null || instructor.trim().isEmpty() || size <= 0) {
            throw new IllegalArgumentException("Provide a course, instructor and positive capacity");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid roster index: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student is required");
        }
        if (students[index] != null) {
            throw new IllegalStateException("Seat already occupied");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        // Empty seats do not contribute to the denominator.
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (Student student : students) {
            if (student != null && (best == null || student.getCredits() > best.getCredits())) {
                best = student;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student student : students) {
            if (student != null) {
                enrolled++;
            }
        }
        return courseName + " | Instructor: " + instructor
                + " | Enrolled: " + enrolled + "/" + students.length;
    }
}

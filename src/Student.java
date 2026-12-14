import java.util.Locale;

public final class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        gpa = 0.0;
        credits = 0;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }
        return value.trim();
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public void setGpa(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0 || gpa > 4) {
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Cannot add negative credits");
        }
        setCredits(Math.addExact(credits, c));
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s | %-16s | %-22s | GPA %.2f | %d credits",
                id, name, major, gpa, credits);
    }
}

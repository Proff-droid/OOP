package assignment;

public class Student {

    private String name;
    private String major;
    private float gpa;

    public Student() { this("Unknown", "Undeclared", 0); }

    public Student(String name, String major, float gpa) {
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }

    public String study() {
        return name + " studies " + major;
    }

    public void improveGpa(float value) {
        if (value > 0) gpa = Math.min(4, gpa + value);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        if (gpa >= 0 && gpa <= 4) this.gpa = gpa;
    }
}
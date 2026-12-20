package assignment;


public class Human {

    private static int count;
    private String name;
    private int age;
    private boolean married;

    public Human() { this("Unknown", 0, false); }

    public Human(String name, int age, boolean married) {
        this.name = name;
        this.age = age;
        this.married = married;
        count++;
    }

    public String introduce() {
        return "My name is " + name + ", I am " + age + " years old.";
    }

    public void celebrateBirthday() {
        age++;
    }

    public static int getCount() {
        return count;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) this.age = age;
    }

    public boolean isMarried() {
        return married;
    }

    public void setMarried(boolean married) {
        this.married = married;
    }
}
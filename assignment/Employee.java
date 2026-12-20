package assignment;

public class Employee {

    private String name;
    private String position;
    private float salary;

    public Employee() { this("Unknown", "Unassigned", 0); }

    public Employee(String name, String position, float salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public String work() {
        return name + " works as " + position;
    }

    public void raiseSalary(float percent) {
        if (percent > 0) salary += salary * percent / 100;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        if (salary >= 0) this.salary = salary;
    }
}
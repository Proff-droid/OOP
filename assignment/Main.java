
import assignment.Employee;
import assignment.Student;
import assignment.Human;
import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
 
        Scanner scanner = new Scanner(System.in);
 
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
 
        System.out.print("Enter major: ");
        String major = scanner.nextLine();
 
        System.out.print("Enter GPA: ");
        float gpa = scanner.nextFloat();
 
        Student student = new Student(name, major, gpa);
        Student newcomer = new Student();
        Employee employee = new Employee("Alex", "Developer", 350000);
        Employee intern = new Employee();
        Human[] people = {new Human("Anna", 20, false), new Human("Bob", 35, true), new Human()};
 
        System.out.println("\n--- Student ---");
        System.out.println(student.study() + ", GPA: " + student.getGpa());
        student.improveGpa(0.5f);
        System.out.println("GPA after improvement: " + student.getGpa());
        System.out.println(newcomer.study() + ", GPA: " + newcomer.getGpa());
        newcomer.setName("Dana");
        newcomer.setMajor("Math");
        newcomer.setGpa(5);
        System.out.println(newcomer.study() + ", GPA after setGpa(5): " + newcomer.getGpa());
 
        System.out.println("\n--- Employee ---");
        System.out.println(employee.work() + ", salary: " + employee.getSalary());
        employee.raiseSalary(10);
        System.out.println("Salary after 10% raise: " + employee.getSalary());
        System.out.println(intern.work() + ", salary: " + intern.getSalary());
        intern.setName("Sam");
        intern.setPosition("Intern");
        intern.setSalary(100000);
        System.out.println(intern.work() + ", salary: " + intern.getSalary());
 
        System.out.println("\n--- People ---");
        for (Human person : people) {
            System.out.println(person.introduce());
            person.celebrateBirthday();
            System.out.println("Age after birthday: " + person.getAge());
        }
        people[2].setAge(-5);
        System.out.println("Age after setAge(-5): " + people[2].getAge());
        System.out.println("Humans created: " + Human.getCount());
    }
}
public class Practice {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Student1";
        student1.age = 20;
        student1.group = "SE-2605";

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.group);

        Student student2 = new Student( "Student2",18, "SE-2605");

        Student student3 = new Student( "Student3", 19);
    }
}

public class Student {
    String name;
    int age;
    String group;

    public Student(){
    }
    public Student(String name, int age, String group){
        this.name = name ;
        this.age = age;
        this.group = group;
    }
    public Student(String name, int age){
        this.name = name;
        this.age = age;
        this.group = "SE-0000";
    }
}

public class Constructor {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student("Ravi");
    }
}
class Student{
    String name;
    int roll;
    //Non parametric constructor
    Student(){
        System.out.println("constructor is called!");
    }
    // parametric constructor
    Student(String name){
        this.name=name;
    }
}

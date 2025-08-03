//parent class and child class have same function name but diff implementation
public class Methodoverriding {
    public static void main(String[] args) {
        
    }
}
class Animal{
    void eat(){
        System.out.println("eats anything");
    }
}
class Deer extends Animal{
    void eat(){
        System.out.println("eats grass");
    }
}
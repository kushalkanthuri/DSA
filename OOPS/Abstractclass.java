public class Abstractclass {
    public static void main(String[] args) {
        Deer d=new Deer();
        d.walk();
        Hen h=new Hen();
        h.walk();

    }
}
abstract class Animal{
    void eat(){
        System.out.println("eats");
    }
    //Animal class knows there is a walk function but it does know how it works 
    abstract void walk();
}
//child class oka parent class abstract avuthey it must implement parent abstract methods in child class
class Deer extends Animal{
    void walk(){
        System.out.println("Walk with 4 legs");
    }
}
class Hen extends Animal{
    void walk(){
        System.out.println("Walk with 2 legs");
    }
}
